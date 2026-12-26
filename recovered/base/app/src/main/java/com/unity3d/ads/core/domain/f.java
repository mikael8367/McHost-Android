package com.unity3d.ads.core.domain;

import com.unity3d.ads.core.data.model.AdObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class f implements kg.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f18838a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ HandleInvocationsFromAdViewer f18839b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final /* synthetic */ AdObject f18840c;

    public /* synthetic */ f(AdObject adObject, HandleInvocationsFromAdViewer handleInvocationsFromAdViewer) {
        this.f18838a = 18;
        this.f18840c = adObject;
        this.f18839b = handleInvocationsFromAdViewer;
    }

    @Override // kg.a
    public final Object invoke() {
        switch (this.f18838a) {
            case 0:
                return HandleInvocationsFromAdViewer.invoke$lambda$25(this.f18839b, this.f18840c);
            case 1:
                return HandleInvocationsFromAdViewer.invoke$lambda$26(this.f18839b, this.f18840c);
            case 2:
                return HandleInvocationsFromAdViewer.invoke$lambda$27(this.f18839b, this.f18840c);
            case 3:
                return HandleInvocationsFromAdViewer.invoke$lambda$10(this.f18839b, this.f18840c);
            case 4:
                return HandleInvocationsFromAdViewer.invoke$lambda$28(this.f18839b, this.f18840c);
            case 5:
                return HandleInvocationsFromAdViewer.invoke$lambda$31(this.f18839b, this.f18840c);
            case 6:
                return HandleInvocationsFromAdViewer.invoke$lambda$33(this.f18839b, this.f18840c);
            case 7:
                return HandleInvocationsFromAdViewer.invoke$lambda$34(this.f18839b, this.f18840c);
            case 8:
                return HandleInvocationsFromAdViewer.invoke$lambda$36(this.f18839b, this.f18840c);
            case 9:
                return HandleInvocationsFromAdViewer.invoke$lambda$37(this.f18839b, this.f18840c);
            case 10:
                return HandleInvocationsFromAdViewer.invoke$lambda$38(this.f18839b, this.f18840c);
            case 11:
                return HandleInvocationsFromAdViewer.invoke$lambda$41(this.f18839b, this.f18840c);
            case 12:
                return HandleInvocationsFromAdViewer.invoke$lambda$42(this.f18839b, this.f18840c);
            case 13:
                return HandleInvocationsFromAdViewer.invoke$lambda$43(this.f18839b, this.f18840c);
            case 14:
                return HandleInvocationsFromAdViewer.invoke$lambda$46(this.f18839b, this.f18840c);
            case 15:
                return HandleInvocationsFromAdViewer.invoke$lambda$53(this.f18839b, this.f18840c);
            case 16:
                return HandleInvocationsFromAdViewer.invoke$lambda$6(this.f18839b, this.f18840c);
            case 17:
                return HandleInvocationsFromAdViewer.invoke$lambda$7(this.f18839b, this.f18840c);
            default:
                return HandleInvocationsFromAdViewer.invoke$lambda$8(this.f18840c, this.f18839b);
        }
    }

    public /* synthetic */ f(HandleInvocationsFromAdViewer handleInvocationsFromAdViewer, AdObject adObject, int i4) {
        this.f18838a = i4;
        this.f18839b = handleInvocationsFromAdViewer;
        this.f18840c = adObject;
    }
}
