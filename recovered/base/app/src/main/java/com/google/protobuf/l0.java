package com.google.protobuf;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l0 implements l5 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final CodedOutputStream f18529a;

    public l0(CodedOutputStream codedOutputStream) {
        CodedOutputStream codedOutputStream2 = (CodedOutputStream) Internal.checkNotNull(codedOutputStream, "output");
        this.f18529a = codedOutputStream2;
        codedOutputStream2.wrapper = this;
    }

    public final void a(int i4, ByteString byteString) {
        this.f18529a.writeBytes(i4, byteString);
    }

    public final void b(int i4, int i10) {
        this.f18529a.writeFixed32(i4, i10);
    }

    public final void c(int i4, long j) {
        this.f18529a.writeFixed64(i4, j);
    }

    public final void d(int i4, Object obj, x3 x3Var) {
        this.f18529a.writeGroup(i4, (MessageLite) obj, x3Var);
    }

    public final void e(int i4, int i10) {
        this.f18529a.writeInt32(i4, i10);
    }

    public final void f(int i4, long j) {
        this.f18529a.writeInt64(i4, j);
    }

    public final void g(int i4, Object obj, x3 x3Var) {
        this.f18529a.writeMessage(i4, (MessageLite) obj, x3Var);
    }

    public final void h(int i4, Object obj) {
        boolean z2 = obj instanceof ByteString;
        CodedOutputStream codedOutputStream = this.f18529a;
        if (z2) {
            codedOutputStream.writeRawMessageSetExtension(i4, (ByteString) obj);
        } else {
            codedOutputStream.writeMessageSetExtension(i4, (MessageLite) obj);
        }
    }
}
