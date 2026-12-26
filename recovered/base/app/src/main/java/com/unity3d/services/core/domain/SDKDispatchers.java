package com.unity3d.services.core.domain;

import bh.d;
import bh.e;
import ug.p0;
import ug.y;
import zg.n;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class SDKDispatchers implements ISDKDispatchers {

    /* JADX INFO: renamed from: default, reason: not valid java name */
    private final y f0default;

    /* JADX INFO: renamed from: io, reason: collision with root package name */
    private final y f18894io;
    private final y main;

    public SDKDispatchers() {
        e eVar = p0.f33590a;
        this.f18894io = d.f2868b;
        this.f0default = p0.f33590a;
        this.main = n.f37547a;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public y getDefault() {
        return this.f0default;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public y getIo() {
        return this.f18894io;
    }

    @Override // com.unity3d.services.core.domain.ISDKDispatchers
    public y getMain() {
        return this.main;
    }
}
