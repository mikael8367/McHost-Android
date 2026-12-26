package com.google.android.gms.internal.ads;

import android.content.Intent;
import android.media.MediaCodec;
import android.os.Build;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.Message;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.concurrent.atomic.AtomicReference;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class ly1 extends Handler {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f10389a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f10390b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ly1(Object obj, Looper looper, int i4) {
        super(looper);
        this.f10389a = i4;
        this.f10390b = obj;
    }

    @Override // android.os.Handler
    public final void handleMessage(Message message) {
        int size;
        com.google.android.gms.internal.p000firebaseauthapi.f[] fVarArr;
        switch (this.f10389a) {
            case 0:
                ny1 ny1Var = (ny1) this.f10390b;
                ny1Var.getClass();
                int i4 = message.what;
                my1 my1Var = null;
                if (i4 == 1) {
                    my1 my1Var2 = (my1) message.obj;
                    try {
                        ny1Var.f11055a.queueInputBuffer(my1Var2.f10719a, 0, my1Var2.f10720b, my1Var2.f10722d, my1Var2.f10723e);
                        break;
                    } catch (RuntimeException e10) {
                        AtomicReference atomicReference = ny1Var.f11058d;
                        while (!atomicReference.compareAndSet(null, e10) && atomicReference.get() == null) {
                        }
                    }
                    my1Var = my1Var2;
                } else if (i4 == 2) {
                    my1 my1Var3 = (my1) message.obj;
                    int i10 = my1Var3.f10719a;
                    MediaCodec.CryptoInfo cryptoInfo = my1Var3.f10721c;
                    long j = my1Var3.f10722d;
                    int i11 = my1Var3.f10723e;
                    try {
                        if (Build.VERSION.SDK_INT < 31) {
                            synchronized (ny1.D) {
                                ny1Var.f11055a.queueSecureInputBuffer(i10, 0, cryptoInfo, j, i11);
                            }
                        } else {
                            ny1Var.f11055a.queueSecureInputBuffer(i10, 0, cryptoInfo, j, i11);
                        }
                        break;
                    } catch (RuntimeException e11) {
                        AtomicReference atomicReference2 = ny1Var.f11058d;
                        while (!atomicReference2.compareAndSet(null, e11) && atomicReference2.get() == null) {
                        }
                    }
                    my1Var = my1Var3;
                } else if (i4 == 3) {
                    ny1Var.f11059e.a();
                } else if (i4 != 4) {
                    AtomicReference atomicReference3 = ny1Var.f11058d;
                    IllegalStateException illegalStateException = new IllegalStateException(String.valueOf(message.what));
                    while (!atomicReference3.compareAndSet(null, illegalStateException) && atomicReference3.get() == null) {
                    }
                } else {
                    try {
                        ny1Var.f11055a.setParameters((Bundle) message.obj);
                        break;
                    } catch (RuntimeException e12) {
                        AtomicReference atomicReference4 = ny1Var.f11058d;
                        while (!atomicReference4.compareAndSet(null, e12) && atomicReference4.get() == null) {
                        }
                    }
                }
                if (my1Var != null) {
                    ArrayDeque arrayDeque = ny1.C;
                    synchronized (arrayDeque) {
                        arrayDeque.add(my1Var);
                        break;
                    }
                    return;
                }
                return;
            default:
                if (message.what != 1) {
                    super.handleMessage(message);
                    return;
                }
                q4.b bVar = (q4.b) this.f10390b;
                while (true) {
                    synchronized (bVar.f30320b) {
                        try {
                            size = bVar.f30322d.size();
                            if (size <= 0) {
                                return;
                            }
                            fVarArr = new com.google.android.gms.internal.p000firebaseauthapi.f[size];
                            bVar.f30322d.toArray(fVarArr);
                            bVar.f30322d.clear();
                        } catch (Throwable th2) {
                            throw th2;
                        }
                    }
                    for (int i12 = 0; i12 < size; i12++) {
                        com.google.android.gms.internal.p000firebaseauthapi.f fVar = fVarArr[i12];
                        int size2 = ((ArrayList) fVar.f16407c).size();
                        for (int i13 = 0; i13 < size2; i13++) {
                            q4.a aVar = (q4.a) ((ArrayList) fVar.f16407c).get(i13);
                            if (!aVar.f30316d) {
                                aVar.f30314b.onReceive(bVar.f30319a, (Intent) fVar.f16406b);
                            }
                        }
                    }
                }
                break;
        }
    }
}
