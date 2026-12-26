package com.unity3d.ads.core.domain.privacy;

import cf.th;
import com.unity3d.services.core.misc.JsonFlattenerRules;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class LegacyUserConsentFlattenerRulesUseCase implements FlattenerRulesUseCase {
    @Override // com.unity3d.ads.core.domain.privacy.FlattenerRulesUseCase
    public JsonFlattenerRules invoke() {
        return new JsonFlattenerRules(th.G("privacy", "unity", "pipl"), th.E("value"), th.G("ts", "exclude", "pii", "nonBehavioral", "nonbehavioral"));
    }
}
