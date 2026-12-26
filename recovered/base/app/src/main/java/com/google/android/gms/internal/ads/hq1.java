package com.google.android.gms.internal.ads;

import com.google.protobuf.ByteString;
import java.util.ArrayDeque;
import java.util.Iterator;
import java.util.NoSuchElementException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class hq1 implements Iterator {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f8778a = 0;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final ArrayDeque f8779b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public Object f8780c;

    public hq1(qo1 qo1Var) {
        if (!(qo1Var instanceof iq1)) {
            this.f8779b = null;
            this.f8780c = (no1) qo1Var;
            return;
        }
        iq1 iq1Var = (iq1) qo1Var;
        ArrayDeque arrayDeque = new ArrayDeque(iq1Var.C);
        this.f8779b = arrayDeque;
        arrayDeque.push(iq1Var);
        qo1 qo1Var2 = iq1Var.f9134d;
        while (qo1Var2 instanceof iq1) {
            iq1 iq1Var2 = (iq1) qo1Var2;
            this.f8779b.push(iq1Var2);
            qo1Var2 = iq1Var2.f9134d;
        }
        this.f8780c = (no1) qo1Var2;
    }

    public com.google.protobuf.s a() {
        com.google.protobuf.s sVar;
        com.google.protobuf.s sVar2 = (com.google.protobuf.s) this.f8780c;
        if (sVar2 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f8779b;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                sVar = null;
                break;
            }
            ByteString byteString = ((com.google.protobuf.w3) arrayDeque.pop()).f18620c;
            while (byteString instanceof com.google.protobuf.w3) {
                com.google.protobuf.w3 w3Var = (com.google.protobuf.w3) byteString;
                arrayDeque.push(w3Var);
                byteString = w3Var.f18619b;
            }
            sVar = (com.google.protobuf.s) byteString;
        } while (sVar.isEmpty());
        this.f8780c = sVar;
        return sVar2;
    }

    public no1 b() {
        no1 no1Var;
        no1 no1Var2 = (no1) this.f8780c;
        if (no1Var2 == null) {
            throw new NoSuchElementException();
        }
        do {
            ArrayDeque arrayDeque = this.f8779b;
            no1Var = null;
            if (arrayDeque == null || arrayDeque.isEmpty()) {
                break;
            }
            qo1 qo1Var = ((iq1) arrayDeque.pop()).f9135e;
            while (qo1Var instanceof iq1) {
                iq1 iq1Var = (iq1) qo1Var;
                arrayDeque.push(iq1Var);
                qo1Var = iq1Var.f9134d;
            }
            no1Var = (no1) qo1Var;
        } while (no1Var.f() == 0);
        this.f8780c = no1Var;
        return no1Var2;
    }

    @Override // java.util.Iterator
    public final boolean hasNext() {
        switch (this.f8778a) {
            case 0:
                return ((no1) this.f8780c) != null;
            default:
                return ((com.google.protobuf.s) this.f8780c) != null;
        }
    }

    @Override // java.util.Iterator
    public final /* bridge */ /* synthetic */ Object next() {
        switch (this.f8778a) {
            case 0:
                return b();
            default:
                return a();
        }
    }

    @Override // java.util.Iterator
    public final void remove() {
        switch (this.f8778a) {
            case 0:
                throw new UnsupportedOperationException();
            default:
                throw new UnsupportedOperationException();
        }
    }

    public hq1(ByteString byteString) {
        if (byteString instanceof com.google.protobuf.w3) {
            com.google.protobuf.w3 w3Var = (com.google.protobuf.w3) byteString;
            ArrayDeque arrayDeque = new ArrayDeque(w3Var.f18622e);
            this.f8779b = arrayDeque;
            arrayDeque.push(w3Var);
            ByteString byteString2 = w3Var.f18619b;
            while (byteString2 instanceof com.google.protobuf.w3) {
                com.google.protobuf.w3 w3Var2 = (com.google.protobuf.w3) byteString2;
                this.f8779b.push(w3Var2);
                byteString2 = w3Var2.f18619b;
            }
            this.f8780c = (com.google.protobuf.s) byteString2;
            return;
        }
        this.f8779b = null;
        this.f8780c = (com.google.protobuf.s) byteString;
    }
}
