package com.unity3d.ads.adplayer;

import android.content.Context;
import com.unity3d.ads.core.data.model.AdObject;
import com.unity3d.ads.core.data.repository.FocusRepository;
import com.unity3d.ads.core.data.repository.OrientationRepository;
import com.unity3d.ads.core.data.repository.SessionRepository;
import com.unity3d.ads.core.domain.SendDiagnosticEvent;
import kotlin.jvm.internal.m;
import ug.c0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class DisplayRecovererKt {
    public static final DisplayRecovererFactory displayRecovererFactory(final SessionRepository sessionRepository, final FocusRepository focusRepository, final SendDiagnosticEvent sendDiagnosticEvent, final Context context, final OrientationRepository orientationRepository) {
        m.f(sessionRepository, "sessionRepository");
        m.f(focusRepository, "focusRepository");
        m.f(sendDiagnosticEvent, "sendDiagnosticEvent");
        m.f(context, "context");
        m.f(orientationRepository, "orientationRepository");
        return new DisplayRecovererFactory() { // from class: com.unity3d.ads.adplayer.b
            @Override // com.unity3d.ads.adplayer.DisplayRecovererFactory
            public final DisplayRecoverer create(String str, AdObject adObject, AndroidShowOptions androidShowOptions, c0 c0Var) {
                return DisplayRecovererKt.displayRecovererFactory$lambda$1(sessionRepository, focusRepository, sendDiagnosticEvent, context, orientationRepository, str, adObject, androidShowOptions, c0Var);
            }
        };
    }

    /* JADX INFO: Access modifiers changed from: private */
    public static final DisplayRecoverer displayRecovererFactory$lambda$1(SessionRepository sessionRepository, FocusRepository focusRepository, SendDiagnosticEvent sendDiagnosticEvent, Context context, OrientationRepository orientationRepository, String opportunityId, AdObject adObject, AndroidShowOptions showOptions, c0 scope) {
        m.f(opportunityId, "opportunityId");
        m.f(showOptions, "showOptions");
        m.f(scope, "scope");
        if (!sessionRepository.getFeatureFlags().getRecoverFullscreenDisplayEnabled()) {
            return null;
        }
        DisplayRecoverer displayRecoverer = new DisplayRecoverer(opportunityId, adObject, sessionRepository, focusRepository, sendDiagnosticEvent, context, orientationRepository, showOptions);
        displayRecoverer.start(scope);
        return displayRecoverer;
    }
}
