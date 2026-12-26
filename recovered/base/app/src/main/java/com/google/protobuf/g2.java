package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class g2 implements Internal.MapAdapter.Converter {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Internal.EnumLiteMap f18474a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Internal.EnumLite f18475b;

    public g2(Internal.EnumLiteMap enumLiteMap, Internal.EnumLite enumLite) {
        this.f18474a = enumLiteMap;
        this.f18475b = enumLite;
    }

    @Override // com.google.protobuf.Internal.MapAdapter.Converter
    public final Object doBackward(Object obj) {
        return Integer.valueOf(((Internal.EnumLite) obj).getNumber());
    }

    @Override // com.google.protobuf.Internal.MapAdapter.Converter
    public final Object doForward(Object obj) {
        Internal.EnumLite enumLiteFindValueByNumber = this.f18474a.findValueByNumber(((Integer) obj).intValue());
        return enumLiteFindValueByNumber == null ? this.f18475b : enumLiteFindValueByNumber;
    }
}
