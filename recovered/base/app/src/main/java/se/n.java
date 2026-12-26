package se;

import android.graphics.Rect;
import android.os.Bundle;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import android.util.SparseArray;
import com.fatfrog.mchost.R;
import com.google.android.gms.internal.ads.uj0;
import com.google.android.gms.internal.ads.ur;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class n implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32145a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Object f32146b;

    public /* synthetic */ n(Object obj, int i4) {
        this.f32145a = i4;
        this.f32146b = obj;
    }

    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        id.m mVarB;
        id.j jVar = null;
        int i4 = 0;
        switch (this.f32145a) {
            case 0:
                uj0 uj0Var = (uj0) this.f32146b;
                oj.a aVar = (oj.a) uj0Var.F;
                te.f fVar = (te.f) uj0Var.f13597b;
                int i10 = message.what;
                if (i10 != R.id.zxing_decode) {
                    if (i10 != R.id.zxing_preview_failed) {
                        return true;
                    }
                    fVar.f32932h.post(new te.d(fVar, aVar, i4));
                    return true;
                }
                v vVar = (v) message.obj;
                Handler handler = (Handler) uj0Var.f13601f;
                long jCurrentTimeMillis = System.currentTimeMillis();
                Rect rect = (Rect) uj0Var.C;
                vVar.f32166d = rect;
                od.c cVar = vVar.f32163a;
                int i11 = cVar.f28610a;
                if (rect != null) {
                    int i12 = vVar.f32165c;
                    byte[] bArr = cVar.f28611b;
                    int i13 = cVar.f28612c;
                    if (i12 == 90) {
                        byte[] bArr2 = new byte[i11 * i13];
                        int i14 = 0;
                        for (int i15 = 0; i15 < i11; i15++) {
                            for (int i16 = i13 - 1; i16 >= 0; i16--) {
                                bArr2[i14] = bArr[(i16 * i11) + i15];
                                i14++;
                            }
                        }
                        cVar = new od.c(bArr2, i13, i11);
                    } else if (i12 == 180) {
                        int i17 = i11 * i13;
                        byte[] bArr3 = new byte[i17];
                        int i18 = i17 - 1;
                        for (int i19 = 0; i19 < i17; i19++) {
                            bArr3[i18] = bArr[i19];
                            i18--;
                        }
                        cVar = new od.c(bArr3, i11, i13);
                    } else if (i12 == 270) {
                        int i20 = i11 * i13;
                        byte[] bArr4 = new byte[i20];
                        int i21 = i20 - 1;
                        for (int i22 = 0; i22 < i11; i22++) {
                            for (int i23 = i13 - 1; i23 >= 0; i23--) {
                                bArr4[i21] = bArr[(i23 * i11) + i22];
                                i21--;
                            }
                        }
                        cVar = new od.c(bArr4, i13, i11);
                    }
                    Rect rect2 = vVar.f32166d;
                    byte[] bArr5 = cVar.f28611b;
                    int i24 = cVar.f28610a;
                    int iWidth = rect2.width();
                    int iHeight = rect2.height();
                    byte[] bArr6 = new byte[iWidth * iHeight];
                    int i25 = (rect2.top * i24) + rect2.left;
                    for (int i26 = 0; i26 < iHeight; i26++) {
                        System.arraycopy(bArr5, i25, bArr6, i26 * iWidth, iWidth);
                        i25 += i24;
                    }
                    jVar = new id.j(bArr6, iWidth, iHeight, iWidth, iHeight);
                }
                if (jVar != null) {
                    k kVar = (k) uj0Var.f13600e;
                    id.b bVarB = kVar.b(jVar);
                    id.h hVar = kVar.f32142a;
                    kVar.f32143b.clear();
                    try {
                        if (hVar != null) {
                            try {
                                if (hVar.f23855b == null) {
                                    hVar.c(null);
                                }
                                mVarB = hVar.b(bVarB);
                            } catch (Exception unused) {
                                mVarB = null;
                            }
                            break;
                        } else {
                            mVarB = null;
                            try {
                                hVar.c(null);
                                mVarB = hVar.b(bVarB);
                                break;
                            } catch (Exception unused2) {
                            }
                        }
                        hVar.reset();
                    } catch (Throwable th2) {
                        hVar.reset();
                        throw th2;
                    }
                } else {
                    mVarB = null;
                }
                id.m mVar = mVarB;
                if (mVar != null) {
                    Log.d("uj0", "Found barcode in " + (System.currentTimeMillis() - jCurrentTimeMillis) + " ms");
                    if (handler != null) {
                        a aVar2 = new a();
                        aVar2.f32111a = mVar;
                        aVar2.f32112b = vVar;
                        Message messageObtain = Message.obtain(handler, R.id.zxing_decode_succeeded, aVar2);
                        messageObtain.setData(new Bundle());
                        messageObtain.sendToTarget();
                    }
                } else if (handler != null) {
                    Message.obtain(handler, R.id.zxing_decode_failed).sendToTarget();
                }
                if (handler != null) {
                    k kVar2 = (k) uj0Var.f13600e;
                    kVar2.getClass();
                    ArrayList arrayList = new ArrayList(kVar2.f32143b);
                    ArrayList arrayList2 = new ArrayList(arrayList.size());
                    int size = arrayList.size();
                    int i27 = 0;
                    while (i27 < size) {
                        Object obj = arrayList.get(i27);
                        i27++;
                        id.o oVar = (id.o) obj;
                        float f10 = 1;
                        float f11 = oVar.f23873a * f10;
                        Rect rect3 = vVar.f32166d;
                        float f12 = f11 + rect3.left;
                        float f13 = (oVar.f23874b * f10) + rect3.top;
                        if (vVar.f32167e) {
                            f12 = i11 - f12;
                        }
                        arrayList2.add(new id.o(f12, f13));
                    }
                    Message.obtain(handler, R.id.zxing_possible_result_points, arrayList2).sendToTarget();
                }
                fVar.f32932h.post(new te.d(fVar, aVar, 0));
                return true;
            case 1:
                int i28 = message.what;
                te.b bVar = (te.b) this.f32146b;
                bVar.getClass();
                if (i28 != 1) {
                    return false;
                }
                bVar.b();
                return true;
            default:
                int i29 = message.arg1;
                if (Log.isLoggable("MessengerIpcClient", 3)) {
                    StringBuilder sb2 = new StringBuilder(String.valueOf(i29).length() + 30);
                    sb2.append("Received response to request: ");
                    sb2.append(i29);
                    Log.d("MessengerIpcClient", sb2.toString());
                }
                u8.k kVar3 = (u8.k) this.f32146b;
                synchronized (kVar3) {
                    try {
                        SparseArray sparseArray = kVar3.f33365e;
                        u8.l lVar = (u8.l) sparseArray.get(i29);
                        if (lVar != null) {
                            sparseArray.remove(i29);
                            kVar3.d();
                            Bundle data = message.getData();
                            if (!data.getBoolean("unsupported", false)) {
                                switch (lVar.f33371e) {
                                    case 0:
                                        if (data.getBoolean("ack", false)) {
                                            lVar.b(null);
                                        } else {
                                            lVar.c(new ur(11, "Invalid response to one way request", null));
                                        }
                                        break;
                                    default:
                                        Bundle bundle = data.getBundle("data");
                                        if (bundle == null) {
                                            bundle = Bundle.EMPTY;
                                        }
                                        lVar.b(bundle);
                                        break;
                                }
                            } else {
                                lVar.c(new ur(11, "Not supported by GmsCore", null));
                            }
                        } else {
                            StringBuilder sb3 = new StringBuilder(String.valueOf(i29).length() + 39);
                            sb3.append("Received response for unknown request: ");
                            sb3.append(i29);
                            Log.w("MessengerIpcClient", sb3.toString());
                        }
                    } catch (Throwable th3) {
                        throw th3;
                    }
                }
                return true;
        }
    }
}
