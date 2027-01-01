package com.alpharip.staffmod.Prototypes.BurnoutRiskIndicator;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/** Reports missing safeguards and host integrations without changing runtime state. */
public final class BurnoutDiagnostics {
    public List<String> inspect(BurnoutSettings settings, BurnoutAccessAuthorizer authorizer,
                                ObservationRepository observations,
                                RiskAssessmentRepository assessments) {
        List<String> issues = new ArrayList<String>();
        if (!new BurnoutSettingsValidator().validate(settings).isEmpty()) {
            issues.add("Settings are invalid.");
        }
        if (authorizer instanceof DenyAllBurnoutAccessAuthorizer) {
            issues.add("Personal and aggregate access is disabled by the deny-all authorizer.");
        }
        if (observations instanceof InMemoryObservationRepository) {
            issues.add("Observation storage is process-local and not durable.");
        }
        if (assessments instanceof InMemoryRiskAssessmentRepository) {
            issues.add("Assessment storage is process-local and not durable.");
        }
        issues.add("No trusted identity provider or production permission adapter is connected.");
        issues.add("No Forge event, scheduler, GUI or HUD integration is registered.");
        issues.add("No medical or clinical assessment is performed.");
        return Collections.unmodifiableList(issues);
    }
}
