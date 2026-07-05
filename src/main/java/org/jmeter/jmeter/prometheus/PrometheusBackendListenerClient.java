package org.jmeter.jmeter.prometheus;

import org.apache.jmeter.config.Arguments;
import org.apache.jmeter.samplers.SampleResult;
import org.apache.jmeter.visualizers.backend.BackendListenerClient;
import org.apache.jmeter.visualizers.backend.BackendListenerContext;

import java.util.List;

public class PrometheusBackendListenerClient implements BackendListenerClient {
    private boolean started = false;

    @Override
    public void setupTest(BackendListenerContext context) throws Exception {
        System.out.println("====================================");
        System.out.println("Prometheus Backend Listener Started");
        System.out.println("====================================");
        if (!started) {

            int port = Integer.parseInt(context.getParameter("port", "9400"));

            PrometheusServer.start(port);
            PrometheusMetrics.init();

            started = true;
        }
    }

    @Override
    public void handleSampleResults(List<SampleResult> sampleResults, BackendListenerContext context) {
        System.out.println("====================================");
        System.out.println("Handling Sample Results");
        System.out.println("====================================");

        for (SampleResult sample : sampleResults) {

            // Transaction name
            String transaction = sample.getSampleLabel();

            // Response time in seconds
            double responseTime = sample.getTime() / 1000.0;

            PrometheusMetrics.RESPONSE_TIME
                    .labels(transaction)
                    .observe(responseTime);

            // Current running threads
            PrometheusMetrics.CURRENT_THREADS
                    .set(sample.getAllThreads());
        }



    }

    @Override
    public void teardownTest(BackendListenerContext context) throws Exception {
        System.out.println("Stopping Prometheus Listener");
        PrometheusServer.stop();
    }


    @Override
    public Arguments getDefaultParameters() {

        Arguments args = new Arguments();

        args.addArgument("port", "9400");

        args.addArgument(
                "properties",
                "environment,build,application"
        );

        return args;
    }
}
