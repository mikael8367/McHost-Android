package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class s3 implements a3 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final MessageLite f18576a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f18577b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public final Object[] f18578c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final int f18579d;

    public s3(MessageLite messageLite, String str, Object[] objArr) {
        this.f18576a = messageLite;
        this.f18577b = str;
        this.f18578c = objArr;
        char cCharAt = str.charAt(0);
        if (cCharAt < 55296) {
            this.f18579d = cCharAt;
            return;
        }
        int i4 = cCharAt & 8191;
        int i10 = 13;
        int i11 = 1;
        while (true) {
            int i12 = i11 + 1;
            char cCharAt2 = str.charAt(i11);
            if (cCharAt2 < 55296) {
                this.f18579d = i4 | (cCharAt2 << i10);
                return;
            } else {
                i4 |= (cCharAt2 & 8191) << i10;
                i10 += 13;
                i11 = i12;
            }
        }
    }

    @Override // com.google.protobuf.a3
    public final boolean a() {
        return (this.f18579d & 2) == 2;
    }

    @Override // com.google.protobuf.a3
    public final MessageLite b() {
        return this.f18576a;
    }

    @Override // com.google.protobuf.a3
    public final ProtoSyntax getSyntax() {
        int i4 = this.f18579d;
        if ((i4 & 1) != 0) {
            return ProtoSyntax.PROTO2;
        }
        return (i4 & 4) == 4 ? ProtoSyntax.EDITIONS : ProtoSyntax.PROTO3;
    }
}
