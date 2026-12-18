package com.benmora.webcollector.diagnostic;

import org.springframework.boot.diagnostics.AbstractFailureAnalyzer;
import org.springframework.boot.diagnostics.FailureAnalysis;
import java.net.ConnectException;

public class DbConnFailureHandler extends AbstractFailureAnalyzer<ConnectException> {

    @Override
    protected FailureAnalysis analyze(Throwable rootFailure, ConnectException cause) {
        return new FailureAnalysis("Database connection failed", "Check your database configuration", cause);
    }

}
