package com.unity3d.ads.core.domain;

import cf.j5;
import com.unity3d.ads.core.data.repository.SessionRepository;
import kotlin.jvm.internal.m;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class CommonTokenNumberProvider implements TokenNumberProvider {
    private final vf.d number$delegate;

    public CommonTokenNumberProvider(SessionRepository sessionRepository) {
        m.f(sessionRepository, "sessionRepository");
        this.number$delegate = j5.z(new a(sessionRepository, 4));
    }

    private final int getNumber() {
        return ((Number) this.number$delegate.getValue()).intValue();
    }

    @Override // com.unity3d.ads.core.domain.TokenNumberProvider
    public int invoke() {
        return getNumber();
    }
}
