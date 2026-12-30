from types import SimpleNamespace

import httpx
import pytest

from scripts.koali_service import add_local_orgo_health


@pytest.mark.parametrize(
    'orgo_status, body, expected',
    [
        (200, {'ok': True, 'data': {'organizationId': 'expected-org'}}, 200),
        (200, {'ok': True, 'data': {'organizationId': 'other-org'}}, 503),
        (200, {'ok': False, 'data': {'organizationId': 'expected-org'}}, 503),
        (401, {}, 503),
        (302, {}, 503),
    ],
)
def test_local_orgo_health_checks_active_binding(harness, monkeypatch, orgo_status, body, expected):
    client, app, _, _ = harness
    app.state.binding = SimpleNamespace(
        ready=True, base_url='http://127.0.0.1:21115/', token='test-token',
        organization='expected-org',
    )
    add_local_orgo_health(app)
    requests = []

    def read_orgo(url, **options):
        requests.append((url, options))
        return httpx.Response(orgo_status, json=body)

    monkeypatch.setattr(httpx, 'get', read_orgo)
    response = client.get('/health/orgo')
    assert response.status_code == expected
    assert response.json() == {
        'status': 'ready' if expected == 200 else 'unavailable',
        'orgo_ready': expected == 200,
    }
    assert requests == [(
        'http://127.0.0.1:21115/api/v3/auth/me',
        {
            'headers': {'Authorization': 'Bearer test-token', 'X-Organization-ID': 'expected-org'},
            'timeout': 2.0,
            'follow_redirects': False,
            'trust_env': False,
        },
    )]


@pytest.mark.parametrize('origin', ['https://example.test', 'http://127.0.0.1:21115/other'])
def test_local_orgo_health_refuses_unexpected_origin(harness, monkeypatch, origin):
    client, app, _, _ = harness
    app.state.binding = SimpleNamespace(
        ready=True, base_url=origin, token='test-token', organization='expected-org',
    )
    add_local_orgo_health(app)

    def unexpected_request(*args, **options):
        pytest.fail('Kor sent the binding credentials to an unapproved origin')

    monkeypatch.setattr(httpx, 'get', unexpected_request)
    response = client.get('/health/orgo')
    assert response.status_code == 503
    assert response.json() == {'status': 'unavailable', 'orgo_ready': False}


def test_orgo_probe_does_not_change_kor_service_readiness(harness, monkeypatch):
    client, app, _, _ = harness
    add_local_orgo_health(app)

    def unexpected_request(*args, **options):
        pytest.fail('Kor attempted an Orgo request without binding credentials')

    monkeypatch.setattr(httpx, 'get', unexpected_request)
    assert client.get('/health/orgo').status_code == 503
    assert client.get('/health/ready').status_code == 200
