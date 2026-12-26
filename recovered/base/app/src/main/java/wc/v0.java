package wc;

import com.google.protobuf.Internal;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public enum v0 implements Internal.EnumLite {
    SOURCE_UNKNOWN(0),
    FL_LEGACY_V1(1);


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f34919a;

    v0(int i4) {
        this.f34919a = i4;
    }

    @Override // com.google.protobuf.Internal.EnumLite
    public final int getNumber() {
        return this.f34919a;
    }
}
