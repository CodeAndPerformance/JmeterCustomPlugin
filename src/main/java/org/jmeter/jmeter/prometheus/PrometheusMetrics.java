package org.jmeter.jmeter.prometheus;

import io.prometheus.client.Gauge;
import io.prometheus.client.Histogram;

public class PrometheusMetrics {

    // Simple "plugin is alive" metric
    public static final Gauge UP = Gauge.build()
            .name("jmeter_up")
            .help("JMeter Prometheus plugin status")
            .register();

    public static final Gauge CURRENT_THREADS = Gauge.build()
            .name("jmeter_current_threads")
            .help("Current active threads")
            .register();

    public static final Histogram RESPONSE_TIME = Histogram.build()
            .name("jmeter_transaction_response_time_seconds")
            .help("Transaction response time")
            .labelNames("transaction")
            .buckets(
                    0.1,
                    0.25,
                    0.5,
                    1,
                    2,
                    5,
                    10,
                    20,
                    30
            )
            .register();

    public static void init() {
        UP.set(1);
    }
}
