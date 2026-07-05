
## Intended use
This project is provided for study and learning purposes only and is not intended for distribution or commercial use.
Use at your own risk; there is no warranty or guarantee of suitability for production environments.

# JMeter Prometheus Backend Listener Plugin
Java (Maven) plugin that implements a JMeter `BackendListenerClient` to publish test metrics
to Prometheus using the `simpleclient` library. The plugin starts an embedded HTTP server
that exposes metrics at `/metrics` and records response time histograms (per transaction),
current thread counts, and an "up" gauge.

## Features
- Implements `org.apache.jmeter.visualizers.backend.BackendListenerClient` (`PrometheusBackendListenerClient`).
- Publishes metrics via `io.prometheus:simpleclient` and exposes them with `simpleclient_httpserver`.
- Embedded HTTP server serving `/metrics` (default port 9400, configurable).
- Metrics defined in `PrometheusMetrics`: response time histogram (`transaction` label), current threads gauge, and an `up` gauge.

## Intended use
This project is provided for study and learning purposes only and is not intended for distribution or commercial use.
Use at your own risk; there is no warranty or guarantee of suitability for production environments.

## License
See project files for license information or add a `LICENSE` file if desired.

