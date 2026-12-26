package com.google.protobuf;

import com.google.android.gms.internal.ads.hq1;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class u3 extends n {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final hq1 f18589a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public ByteString.ByteIterator f18590b = a();

    public u3(w3 w3Var) {
        this.f18589a = new hq1(w3Var);
    }

    /* JADX WARN: Type inference failed for: r0v3, types: [com.google.protobuf.ByteString$ByteIterator] */
    public final ByteString.ByteIterator a() {
        hq1 hq1Var = this.f18589a;
        if (hq1Var.hasNext()) {
            return hq1Var.a().iterator2();
        }
        return null;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        return this.f18590b != null;
    }

    @Override // com.google.protobuf.ByteString.ByteIterator
    public final byte nextByte() {
        ByteString.ByteIterator byteIterator = this.f18590b;
        if (byteIterator == null) {
            throw new NoSuchElementException();
        }
        byte bNextByte = byteIterator.nextByte();
        if (!this.f18590b.hasNext()) {
            this.f18590b = a();
        }
        return bNextByte;
    }
}
