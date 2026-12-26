package se;

import android.graphics.Rect;
import android.os.Handler;
import android.os.Message;
import android.util.Log;
import com.fatfrog.mchost.R;
import com.google.android.gms.common.api.internal.j0;
import com.google.android.gms.internal.p000firebaseauthapi.j7;
import com.journeyapps.barcodescanner.BarcodeView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.journeyapps.barcodescanner.ViewfinderView;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class b implements Handler.Callback {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f32113a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ BarcodeView f32114b;

    public /* synthetic */ b(BarcodeView barcodeView, int i4) {
        this.f32113a = i4;
        this.f32114b = barcodeView;
    }

    /* JADX WARN: Code duplicated, block: B:63:0x01a1  */
    @Override // android.os.Handler.Callback
    public final boolean handleMessage(Message message) {
        j7 j7Var;
        j0 j0Var;
        boolean z2 = false;
        switch (this.f32113a) {
            case 0:
                BarcodeView barcodeView = this.f32114b;
                int i4 = message.what;
                if (i4 == R.id.zxing_decode_succeeded) {
                    a aVar = (a) message.obj;
                    if (aVar == null || (j7Var = barcodeView.f18695a0) == null) {
                        z2 = true;
                    } else {
                        z2 = true;
                        if (barcodeView.W != 1) {
                            n6.d dVar = (n6.d) j7Var.f16542b;
                            ((j) dVar.f28400a).f32131b.f18701a.g();
                            ea.g gVar = ((j) dVar.f28400a).f32138i;
                            synchronized (gVar) {
                                if (gVar.f20777b) {
                                    gVar.a();
                                }
                                break;
                            }
                            ((j) dVar.f28400a).j.post(new pc.b(5, dVar, aVar));
                            if (barcodeView.W == 2) {
                                barcodeView.W = 1;
                                barcodeView.f18695a0 = null;
                                barcodeView.i();
                                return true;
                            }
                            z2 = true;
                        }
                    }
                } else if (i4 == R.id.zxing_decode_failed) {
                    z2 = true;
                } else if (i4 == R.id.zxing_possible_result_points) {
                    List<id.o> list = (List) message.obj;
                    j7 j7Var2 = barcodeView.f18695a0;
                    if (j7Var2 != null) {
                        z2 = true;
                        if (barcodeView.W != 1) {
                            j7Var2.getClass();
                            for (id.o oVar : list) {
                                ViewfinderView viewfinderView = ((DecoratedBarcodeView) j7Var2.f16543c).f18702b;
                                if (viewfinderView.C.size() < 20) {
                                    viewfinderView.C.add(oVar);
                                }
                            }
                        }
                    } else {
                        z2 = true;
                    }
                }
                return z2;
            default:
                BarcodeView barcodeView2 = this.f32114b;
                e eVar = barcodeView2.U;
                int i10 = message.what;
                if (i10 != R.id.zxing_prewiew_size_ready) {
                    if (i10 == R.id.zxing_camera_error) {
                        Exception exc = (Exception) message.obj;
                        if (barcodeView2.f32119a != null) {
                            barcodeView2.g();
                            eVar.c(exc);
                        }
                    } else if (i10 == R.id.zxing_camera_closed) {
                        eVar.a();
                    }
                    return false;
                }
                u uVar = (u) message.obj;
                barcodeView2.J = uVar;
                u uVar2 = barcodeView2.I;
                if (uVar2 != null) {
                    if (uVar == null || (j0Var = barcodeView2.G) == null) {
                        barcodeView2.N = null;
                        barcodeView2.M = null;
                        barcodeView2.K = null;
                        throw new IllegalStateException("containerSize or previewSize is not set yet");
                    }
                    int i11 = uVar.f32161a;
                    int i12 = uVar.f32162b;
                    int i13 = uVar2.f32161a;
                    int i14 = uVar2.f32162b;
                    Rect rectB = ((te.k) j0Var.f6015d).b(uVar, (u) j0Var.f6014c);
                    if (rectB.width() > 0 && rectB.height() > 0) {
                        barcodeView2.K = rectB;
                        Rect rect = new Rect(0, 0, i13, i14);
                        Rect rect2 = barcodeView2.K;
                        Rect rect3 = new Rect(rect);
                        rect3.intersect(rect2);
                        if (barcodeView2.O != null) {
                            rect3.inset(Math.max(0, (rect3.width() - barcodeView2.O.f32161a) / 2), Math.max(0, (rect3.height() - barcodeView2.O.f32162b) / 2));
                        } else {
                            int iMin = (int) Math.min(((double) rect3.width()) * barcodeView2.P, ((double) rect3.height()) * barcodeView2.P);
                            rect3.inset(iMin, iMin);
                            if (rect3.height() > rect3.width()) {
                                rect3.inset(0, (rect3.height() - rect3.width()) / 2);
                            }
                        }
                        barcodeView2.M = rect3;
                        Rect rect4 = new Rect(barcodeView2.M);
                        Rect rect5 = barcodeView2.K;
                        rect4.offset(-rect5.left, -rect5.top);
                        Rect rect6 = new Rect((rect4.left * i11) / barcodeView2.K.width(), (rect4.top * i12) / barcodeView2.K.height(), (rect4.right * i11) / barcodeView2.K.width(), (rect4.bottom * i12) / barcodeView2.K.height());
                        barcodeView2.N = rect6;
                        if (rect6.width() <= 0 || barcodeView2.N.height() <= 0) {
                            barcodeView2.N = null;
                            barcodeView2.M = null;
                            Log.w("f", "Preview frame is too small");
                        } else {
                            eVar.e();
                        }
                    }
                    barcodeView2.requestLayout();
                    barcodeView2.e();
                }
                return true;
        }
    }
}
