package androidx.datastore.preferences.protobuf;

import af.x2;
import android.app.Activity;
import android.app.KeyguardManager;
import android.content.Context;
import android.graphics.Paint;
import android.graphics.Point;
import android.graphics.Rect;
import android.icu.text.DecimalFormatSymbols;
import android.os.Build;
import android.text.TextDirectionHeuristic;
import android.text.TextDirectionHeuristics;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.method.PasswordTransformationMethod;
import android.util.DisplayMetrics;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import android.view.WindowManager;
import android.widget.AdapterView;
import android.widget.ImageView;
import android.widget.TextView;
import com.google.android.gms.internal.ads.h51;
import com.google.android.gms.internal.ads.hq0;
import com.google.android.gms.internal.ads.i51;
import com.google.android.gms.internal.ads.u41;
import com.google.android.gms.internal.ads.ul;
import com.google.android.gms.internal.ads.vf0;
import com.google.android.gms.internal.ads.wl;
import com.google.android.gms.internal.ads.yl;
import com.unity3d.services.UnityAdsConstants;
import java.lang.ref.WeakReference;
import java.lang.reflect.InvocationTargetException;
import java.nio.ByteBuffer;
import java.nio.CharBuffer;
import java.nio.IntBuffer;
import java.nio.charset.Charset;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import kb.a2;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class l1 {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static h1.f f1336b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public static h1.f f1337c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public static h1.f f1338d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public static h1.f f1339e;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f1340a;

    public /* synthetic */ l1(int i4) {
        this.f1340a = i4;
    }

    public static JSONObject A(Context context, Map map, Map map2, View view, ImageView.ScaleType scaleType) {
        int[] iArr;
        JSONObject jSONObject;
        ViewGroup.LayoutParams layoutParams;
        JSONObject jSONObject2 = new JSONObject();
        if (map != null && view != null) {
            int i4 = 2;
            int[] iArr2 = new int[2];
            view.getLocationOnScreen(iArr2);
            Iterator it = map.entrySet().iterator();
            while (it.hasNext()) {
                Map.Entry entry = (Map.Entry) it.next();
                View view2 = (View) ((WeakReference) entry.getValue()).get();
                if (view2 != null) {
                    int[] iArr3 = new int[i4];
                    view2.getLocationOnScreen(iArr3);
                    JSONObject jSONObject3 = new JSONObject();
                    JSONObject jSONObject4 = new JSONObject();
                    Iterator it2 = it;
                    try {
                        int measuredWidth = view2.getMeasuredWidth();
                        iArr = iArr2;
                        try {
                            v7.p pVar = v7.p.f34156g;
                            jSONObject4.put("width", pVar.f34157a.h(context, measuredWidth));
                            jSONObject4.put("height", pVar.f34157a.h(context, view2.getMeasuredHeight()));
                            jSONObject4.put("x", pVar.f34157a.h(context, iArr3[0] - iArr[0]));
                            jSONObject4.put("y", pVar.f34157a.h(context, iArr3[1] - iArr[1]));
                            jSONObject4.put("relative_to", "ad_view");
                            jSONObject3.put("frame", jSONObject4);
                            Rect rect = new Rect();
                            if (view2.getLocalVisibleRect(rect)) {
                                jSONObject = G(context, rect);
                            } else {
                                jSONObject = new JSONObject();
                                jSONObject.put("width", 0);
                                jSONObject.put("height", 0);
                                jSONObject.put("x", pVar.f34157a.h(context, iArr3[0] - iArr[0]));
                                jSONObject.put("y", pVar.f34157a.h(context, iArr3[1] - iArr[1]));
                                jSONObject.put("relative_to", "ad_view");
                            }
                            jSONObject3.put("visible_bounds", jSONObject);
                            if (((String) entry.getKey()).equals("3010")) {
                                ul ulVar = yl.f15219t9;
                                v7.r rVar = v7.r.f34166e;
                                if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
                                    jSONObject3.put("mediaview_graphics_matrix", view2.getMatrix().toShortString());
                                }
                                if (((Boolean) rVar.f34169c.a(yl.f15233u9)).booleanValue() && (layoutParams = view2.getLayoutParams()) != null) {
                                    jSONObject3.put("view_width_layout_type", H(layoutParams.width) - 1);
                                    jSONObject3.put("view_height_layout_type", H(layoutParams.height) - 1);
                                }
                                if (((Boolean) rVar.f34169c.a(yl.f15282x9)).booleanValue()) {
                                    ArrayList arrayList = new ArrayList();
                                    arrayList.add(Integer.valueOf(view2.getId()));
                                    for (ViewParent parent = view2.getParent(); parent instanceof View; parent = parent.getParent()) {
                                        arrayList.add(Integer.valueOf(((View) parent).getId()));
                                    }
                                    jSONObject3.put("view_path", TextUtils.join("/", arrayList));
                                }
                                if (scaleType != null) {
                                    jSONObject3.put("mediaview_scale_type", scaleType.ordinal());
                                }
                            }
                            if (view2 instanceof TextView) {
                                TextView textView = (TextView) view2;
                                jSONObject3.put("text_color", textView.getCurrentTextColor());
                                jSONObject3.put("font_size", textView.getTextSize());
                                jSONObject3.put("text", textView.getText());
                            }
                            jSONObject3.put("is_clickable", map2 != null && map2.containsKey(entry.getKey()) && view2.isClickable());
                            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15299y9)).booleanValue()) {
                                jSONObject3.put("alpha", view2.getAlpha());
                            }
                            jSONObject2.put((String) entry.getKey(), jSONObject3);
                        } catch (JSONException unused) {
                            int i10 = z7.z.f37050b;
                            a8.m.f("Unable to get asset views information");
                        }
                    } catch (JSONException unused2) {
                        iArr = iArr2;
                    }
                    it = it2;
                    iArr2 = iArr;
                    i4 = 2;
                }
            }
        }
        return jSONObject2;
    }

    public static boolean B(byte b10) {
        return b10 > -65;
    }

    public static JSONObject C(String str, Context context, Point point, Point point2) {
        JSONObject jSONObject = null;
        try {
            JSONObject jSONObject2 = new JSONObject();
            try {
                JSONObject jSONObject3 = new JSONObject();
                try {
                    int i4 = point2.x;
                    v7.p pVar = v7.p.f34156g;
                    jSONObject3.put("x", pVar.f34157a.h(context, i4));
                    jSONObject3.put("y", pVar.f34157a.h(context, point2.y));
                    jSONObject3.put("start_x", pVar.f34157a.h(context, point.x));
                    jSONObject3.put("start_y", pVar.f34157a.h(context, point.y));
                    jSONObject = jSONObject3;
                } catch (JSONException e10) {
                    int i10 = z7.z.f37050b;
                    a8.m.d("Error occurred while putting signals into JSON object.", e10);
                }
                jSONObject2.put("click_point", jSONObject);
                jSONObject2.put("asset_id", str);
                return jSONObject2;
            } catch (Exception e11) {
                e = e11;
                jSONObject = jSONObject2;
                int i11 = z7.z.f37050b;
                a8.m.d("Error occurred while grabbing click signals.", e);
                return jSONObject;
            }
        } catch (Exception e12) {
            e = e12;
        }
    }

    public static boolean D(Context context, hq0 hq0Var) {
        h51 h51Var;
        if (!hq0Var.N) {
            return false;
        }
        ul ulVar = yl.f15315z9;
        v7.r rVar = v7.r.f34166e;
        wl wlVar = rVar.f34169c;
        wl wlVar2 = rVar.f34169c;
        if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
            return ((Boolean) wlVar2.a(yl.C9)).booleanValue();
        }
        String str = (String) wlVar2.a(yl.A9);
        if (str.isEmpty() || context == null) {
            return false;
        }
        String packageName = context.getPackageName();
        b1.p pVarD = b1.p.d(new u41(';'));
        Iterator itD = ((i51) pVarD.f1848c).d(pVarD, str);
        do {
            h51Var = (h51) itD;
            if (!h51Var.hasNext()) {
                return false;
            }
        } while (!((String) h51Var.next()).equals(packageName));
        return true;
    }

    public static JSONObject E(Context context) {
        JSONObject jSONObject = new JSONObject();
        z7.d0 d0Var = u7.k.C.f33309c;
        WindowManager windowManager = (WindowManager) context.getSystemService("window");
        DisplayMetrics displayMetrics = new DisplayMetrics();
        windowManager.getDefaultDisplay().getMetrics(displayMetrics);
        try {
            int i4 = displayMetrics.widthPixels;
            v7.p pVar = v7.p.f34156g;
            jSONObject.put("width", pVar.f34157a.h(context, i4));
            jSONObject.put("height", pVar.f34157a.h(context, displayMetrics.heightPixels));
            return jSONObject;
        } catch (JSONException unused) {
            return null;
        }
    }

    public static WindowManager.LayoutParams F() {
        WindowManager.LayoutParams layoutParams = new WindowManager.LayoutParams(-2, -2, 0, 0, -2);
        layoutParams.flags = ((Integer) v7.r.f34166e.f34169c.a(yl.B9)).intValue();
        layoutParams.type = 2;
        layoutParams.gravity = 8388659;
        return layoutParams;
    }

    public static JSONObject G(Context context, Rect rect) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        int i4 = rect.right - rect.left;
        v7.p pVar = v7.p.f34156g;
        jSONObject.put("width", pVar.f34157a.h(context, i4));
        int i10 = rect.bottom - rect.top;
        a8.f fVar = pVar.f34157a;
        jSONObject.put("height", fVar.h(context, i10));
        jSONObject.put("x", fVar.h(context, rect.left));
        jSONObject.put("y", fVar.h(context, rect.top));
        jSONObject.put("relative_to", "self");
        return jSONObject;
    }

    public static int H(int i4) {
        if (i4 != -2) {
            return i4 != -1 ? 2 : 3;
        }
        return 4;
    }

    public static void a(Object obj, String str) {
        if (obj == null) {
            throw new IllegalArgumentException(str);
        }
    }

    public static final int b(List list, kg.e eVar, kg.e eVar2, int i4, int i10, int i11, int i12) {
        int i13 = 0;
        if (i11 == i12) {
            if (!list.isEmpty()) {
                int size = list.size();
                int iMax = 0;
                int i14 = 0;
                float f10 = 0.0f;
                while (i13 < size) {
                    q1.g0 g0Var = (q1.g0) list.get(i13);
                    float fN = n(k(g0Var));
                    int iIntValue = ((Number) eVar.invoke(g0Var, Integer.valueOf(i4))).intValue();
                    if (fN == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        i14 += iIntValue;
                    } else if (fN > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        f10 += fN;
                        iMax = Math.max(iMax, x2.q(iIntValue / fN));
                    }
                    i13++;
                }
                return ((list.size() - 1) * i10) + x2.q(iMax * f10) + i14;
            }
        } else if (!list.isEmpty()) {
            int iMin = Math.min((list.size() - 1) * i10, i4);
            int size2 = list.size();
            int iMax2 = 0;
            float f11 = 0.0f;
            for (int i15 = 0; i15 < size2; i15++) {
                q1.g0 g0Var2 = (q1.g0) list.get(i15);
                float fN2 = n(k(g0Var2));
                if (fN2 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    int iMin2 = Math.min(((Number) eVar2.invoke(g0Var2, Integer.MAX_VALUE)).intValue(), i4 - iMin);
                    iMin += iMin2;
                    iMax2 = Math.max(iMax2, ((Number) eVar.invoke(g0Var2, Integer.valueOf(iMin2))).intValue());
                } else if (fN2 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    f11 += fN2;
                }
            }
            int iQ = f11 == UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT ? 0 : i4 == Integer.MAX_VALUE ? Integer.MAX_VALUE : x2.q(Math.max(i4 - iMin, 0) / f11);
            int size3 = list.size();
            while (i13 < size3) {
                q1.g0 g0Var3 = (q1.g0) list.get(i13);
                float fN3 = n(k(g0Var3));
                if (fN3 > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                    iMax2 = Math.max(iMax2, ((Number) eVar.invoke(g0Var3, Integer.valueOf(iQ != Integer.MAX_VALUE ? x2.q(iQ * fN3) : Integer.MAX_VALUE))).intValue());
                }
                i13++;
            }
            return iMax2;
        }
        return 0;
    }

    public static rh.b e(String str) {
        int length = str.length();
        vf0 vf0Var = new vf0();
        vf0Var.f13882a = 1;
        vf0Var.f13884c = ByteBuffer.allocate(length);
        vf0Var.f13885d = null;
        vf0Var.f13886e = null;
        vf0Var.f13883b = -1;
        CharBuffer charBufferAllocate = CharBuffer.allocate(str.length());
        charBufferAllocate.put(str);
        charBufferAllocate.flip();
        int iRemaining = charBufferAllocate.remaining();
        int iD = t.f.d(vf0Var.f13882a);
        if (iD != 0) {
            if (iD != 1) {
                if (iD == 2 && ((IntBuffer) vf0Var.f13886e).remaining() < iRemaining) {
                    IntBuffer intBufferAllocate = IntBuffer.allocate(vf0.u(((IntBuffer) vf0Var.f13886e).capacity() + iRemaining));
                    ((IntBuffer) vf0Var.f13886e).flip();
                    intBufferAllocate.put((IntBuffer) vf0Var.f13886e);
                    vf0Var.f13886e = intBufferAllocate;
                }
            } else if (((CharBuffer) vf0Var.f13885d).remaining() < iRemaining) {
                CharBuffer charBufferAllocate2 = CharBuffer.allocate(vf0.u(((CharBuffer) vf0Var.f13885d).capacity() + iRemaining));
                ((CharBuffer) vf0Var.f13885d).flip();
                charBufferAllocate2.put((CharBuffer) vf0Var.f13885d);
                vf0Var.f13885d = charBufferAllocate2;
            }
        } else if (((ByteBuffer) vf0Var.f13884c).remaining() < iRemaining) {
            ByteBuffer byteBufferAllocate = ByteBuffer.allocate(vf0.u(((ByteBuffer) vf0Var.f13884c).capacity() + iRemaining));
            ((ByteBuffer) vf0Var.f13884c).flip();
            byteBufferAllocate.put((ByteBuffer) vf0Var.f13884c);
            vf0Var.f13884c = byteBufferAllocate;
        }
        if (!charBufferAllocate.hasArray()) {
            throw new UnsupportedOperationException("TODO");
        }
        int iD2 = t.f.d(vf0Var.f13882a);
        if (iD2 == 0) {
            char[] cArrArray = charBufferAllocate.array();
            int iPosition = charBufferAllocate.position() + charBufferAllocate.arrayOffset();
            int iLimit = charBufferAllocate.limit() + charBufferAllocate.arrayOffset();
            byte[] bArrArray = ((ByteBuffer) vf0Var.f13884c).array();
            int iPosition2 = ((ByteBuffer) vf0Var.f13884c).position() + ((ByteBuffer) vf0Var.f13884c).arrayOffset();
            while (true) {
                if (iPosition < iLimit) {
                    char c10 = cArrArray[iPosition];
                    if (c10 > 255) {
                        charBufferAllocate.position(iPosition - charBufferAllocate.arrayOffset());
                        ByteBuffer byteBuffer = (ByteBuffer) vf0Var.f13884c;
                        byteBuffer.position(iPosition2 - byteBuffer.arrayOffset());
                        if (!Character.isHighSurrogate(c10)) {
                            int iRemaining2 = charBufferAllocate.remaining();
                            ((ByteBuffer) vf0Var.f13884c).flip();
                            CharBuffer charBufferAllocate3 = CharBuffer.allocate(Math.max(((ByteBuffer) vf0Var.f13884c).remaining() + iRemaining2, ((ByteBuffer) vf0Var.f13884c).capacity() / 2));
                            while (((ByteBuffer) vf0Var.f13884c).hasRemaining()) {
                                charBufferAllocate3.put((char) (((ByteBuffer) vf0Var.f13884c).get() & 255));
                            }
                            vf0Var.f13882a = 2;
                            vf0Var.f13884c = null;
                            vf0Var.f13885d = charBufferAllocate3;
                            vf0Var.g(charBufferAllocate);
                            break;
                        }
                        int iRemaining3 = charBufferAllocate.remaining();
                        ((ByteBuffer) vf0Var.f13884c).flip();
                        IntBuffer intBufferAllocate2 = IntBuffer.allocate(Math.max(((ByteBuffer) vf0Var.f13884c).remaining() + iRemaining3, ((ByteBuffer) vf0Var.f13884c).capacity() / 4));
                        while (((ByteBuffer) vf0Var.f13884c).hasRemaining()) {
                            intBufferAllocate2.put(((ByteBuffer) vf0Var.f13884c).get() & 255);
                        }
                        vf0Var.f13882a = 3;
                        vf0Var.f13884c = null;
                        vf0Var.f13886e = intBufferAllocate2;
                        vf0Var.n(charBufferAllocate);
                        break;
                    }
                    bArrArray[iPosition2] = (byte) (c10 & 255);
                    iPosition++;
                    iPosition2++;
                } else {
                    charBufferAllocate.position(iPosition - charBufferAllocate.arrayOffset());
                    ByteBuffer byteBuffer2 = (ByteBuffer) vf0Var.f13884c;
                    byteBuffer2.position(iPosition2 - byteBuffer2.arrayOffset());
                    break;
                }
            }
        } else if (iD2 == 1) {
            vf0Var.g(charBufferAllocate);
        } else if (iD2 == 2) {
            vf0Var.n(charBufferAllocate);
        }
        int iD3 = t.f.d(vf0Var.f13882a);
        if (iD3 == 0) {
            ((ByteBuffer) vf0Var.f13884c).flip();
        } else if (iD3 == 1) {
            ((CharBuffer) vf0Var.f13885d).flip();
        } else if (iD3 == 2) {
            ((IntBuffer) vf0Var.f13886e).flip();
        }
        int i4 = vf0Var.f13882a;
        ByteBuffer byteBuffer3 = (ByteBuffer) vf0Var.f13884c;
        CharBuffer charBuffer = (CharBuffer) vf0Var.f13885d;
        IntBuffer intBuffer = (IntBuffer) vf0Var.f13886e;
        u8.m mVar = new u8.m(i4, byteBuffer3, charBuffer, intBuffer, 5);
        int iD4 = t.f.d(i4);
        if (iD4 == 0) {
            mVar.l();
            int iM = mVar.m();
            byte[] bArrArray2 = byteBuffer3.array();
            mVar.e();
            return new rh.b(iM, bArrArray2, 2);
        }
        if (iD4 == 1) {
            mVar.l();
            int iM2 = mVar.m();
            char[] cArrArray2 = charBuffer.array();
            mVar.e();
            return new rh.b(iM2, cArrArray2, 0);
        }
        if (iD4 != 2) {
            throw new UnsupportedOperationException("Not reached");
        }
        mVar.l();
        int iM3 = mVar.m();
        int[] iArrArray = intBuffer.array();
        mVar.e();
        return new rh.b(iM3, iArrArray, 1);
    }

    public static final h1.f f() {
        h1.f fVar = f1336b;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Add", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(19.0f, 13.0f);
        gVar.g(-6.0f);
        gVar.o(6.0f);
        gVar.g(-2.0f);
        gVar.o(-6.0f);
        gVar.f(5.0f);
        gVar.o(-2.0f);
        gVar.g(6.0f);
        gVar.n(5.0f);
        gVar.g(2.0f);
        gVar.o(6.0f);
        gVar.g(6.0f);
        gVar.o(2.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f1336b = fVarB;
        return fVarB;
    }

    public static final h1.f g() {
        h1.f fVar = f1337c;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Edit", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(3.0f, 17.25f);
        gVar.n(21.0f);
        gVar.g(3.75f);
        gVar.h(17.81f, 9.94f);
        gVar.i(-3.75f, -3.75f);
        gVar.h(3.0f, 17.25f);
        gVar.c();
        gVar.j(20.71f, 7.04f);
        gVar.e(0.39f, -0.39f, 0.39f, -1.02f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.41f);
        gVar.i(-2.34f, -2.34f);
        gVar.e(-0.39f, -0.39f, -1.02f, -0.39f, -1.41f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT);
        gVar.i(-1.83f, 1.83f);
        gVar.i(3.75f, 3.75f);
        gVar.i(1.83f, -1.83f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f1337c = fVarB;
        return fVarB;
    }

    public static Object h(ArrayList arrayList) {
        if (arrayList.isEmpty()) {
            throw new NoSuchElementException();
        }
        return arrayList.get(arrayList.size() - 1);
    }

    public static final h1.f i() {
        h1.f fVar = f1338d;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Link", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVarG = com.google.android.recaptcha.internal.a.g(3.9f, 12.0f);
        gVarG.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.71f, 1.39f, -3.1f, 3.1f, -3.1f);
        gVarG.g(4.0f);
        gVarG.h(11.0f, 7.0f);
        gVarG.h(7.0f, 7.0f);
        gVarG.e(-2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -5.0f, 2.24f, -5.0f, 5.0f);
        gVarG.l(2.24f, 5.0f, 5.0f, 5.0f);
        gVarG.g(4.0f);
        gVarG.o(-1.9f);
        gVarG.h(7.0f, 15.1f);
        gVarG.e(-1.71f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -3.1f, -1.39f, -3.1f, -3.1f);
        gVarG.c();
        gVarG.j(8.0f, 13.0f);
        gVarG.g(8.0f);
        gVarG.o(-2.0f);
        gVarG.h(8.0f, 11.0f);
        gVarG.o(2.0f);
        gVarG.c();
        gVarG.j(17.0f, 7.0f);
        gVarG.g(-4.0f);
        gVarG.o(1.9f);
        gVarG.g(4.0f);
        gVarG.e(1.71f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 3.1f, 1.39f, 3.1f, 3.1f);
        gVarG.l(-1.39f, 3.1f, -3.1f, 3.1f);
        gVarG.g(-4.0f);
        gVarG.h(13.0f, 17.0f);
        gVarG.g(4.0f);
        gVarG.e(2.76f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 5.0f, -2.24f, 5.0f, -5.0f);
        gVarG.l(-2.24f, -5.0f, -5.0f, -5.0f);
        gVarG.c();
        h1.e.a(eVar, gVarG.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f1338d = fVarB;
        return fVarB;
    }

    public static final h1.f j() {
        h1.f fVar = f1339e;
        if (fVar != null) {
            return fVar;
        }
        h1.e eVar = new h1.e("Filled.Report", 24.0f, 24.0f, 24.0f, 24.0f, 0L, 0, false, 96);
        int i4 = h1.i0.f23008a;
        d1.o0 o0Var = new d1.o0(d1.u.f19344b);
        h1.g gVar = new h1.g(0);
        gVar.j(15.73f, 3.0f);
        gVar.h(8.27f, 3.0f);
        gVar.h(3.0f, 8.27f);
        gVar.o(7.46f);
        gVar.h(8.27f, 21.0f);
        gVar.g(7.46f);
        gVar.h(21.0f, 15.73f);
        gVar.h(21.0f, 8.27f);
        gVar.h(15.73f, 3.0f);
        gVar.c();
        gVar.j(12.0f, 17.3f);
        gVar.e(-0.72f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -1.3f, -0.58f, -1.3f, -1.3f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, -0.72f, 0.58f, -1.3f, 1.3f, -1.3f);
        gVar.e(0.72f, UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 1.3f, 0.58f, 1.3f, 1.3f);
        gVar.e(UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT, 0.72f, -0.58f, 1.3f, -1.3f, 1.3f);
        gVar.c();
        gVar.j(13.0f, 13.0f);
        gVar.g(-2.0f);
        gVar.h(11.0f, 7.0f);
        gVar.g(2.0f);
        gVar.o(6.0f);
        gVar.c();
        h1.e.a(eVar, gVar.f22978a, o0Var);
        h1.f fVarB = eVar.b();
        f1339e = fVarB;
        return fVarB;
    }

    public static final x.z0 k(q1.g0 g0Var) {
        Object objF = g0Var.F();
        if (objF instanceof x.z0) {
            return (x.z0) objF;
        }
        return null;
    }

    public static c3.a l(m.c0 c0Var) {
        int i4 = Build.VERSION.SDK_INT;
        if (i4 >= 28) {
            return new c3.a(a3.e.l(c0Var));
        }
        TextPaint textPaint = new TextPaint(c0Var.getPaint());
        TextDirectionHeuristic textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_LTR;
        int breakStrategy = c0Var.getBreakStrategy();
        int hyphenationFrequency = c0Var.getHyphenationFrequency();
        if (c0Var.getTransformationMethod() instanceof PasswordTransformationMethod) {
            textDirectionHeuristic = TextDirectionHeuristics.LTR;
        } else if (i4 < 28 || (c0Var.getInputType() & 15) != 3) {
            boolean z2 = c0Var.getLayoutDirection() == 1;
            switch (c0Var.getTextDirection()) {
                case 2:
                    textDirectionHeuristic = TextDirectionHeuristics.ANYRTL_LTR;
                    break;
                case 3:
                    textDirectionHeuristic = TextDirectionHeuristics.LTR;
                    break;
                case 4:
                    textDirectionHeuristic = TextDirectionHeuristics.RTL;
                    break;
                case 5:
                    textDirectionHeuristic = TextDirectionHeuristics.LOCALE;
                    break;
                case 6:
                    break;
                case 7:
                    textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    break;
                default:
                    if (z2) {
                        textDirectionHeuristic = TextDirectionHeuristics.FIRSTSTRONG_RTL;
                    }
                    break;
            }
        } else {
            byte directionality = Character.getDirectionality(a3.e.c(DecimalFormatSymbols.getInstance(c0Var.getTextLocale()))[0].codePointAt(0));
            textDirectionHeuristic = (directionality == 1 || directionality == 2) ? TextDirectionHeuristics.RTL : TextDirectionHeuristics.LTR;
        }
        return new c3.a(textPaint, textDirectionHeuristic, breakStrategy, hyphenationFrequency);
    }

    public static final int m(KeyEvent keyEvent) {
        int action = keyEvent.getAction();
        if (action != 0) {
            return action != 1 ? 0 : 1;
        }
        return 2;
    }

    public static final float n(x.z0 z0Var) {
        return z0Var != null ? z0Var.f35279a : UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT;
    }

    public static boolean o(int i4) {
        int type = Character.getType(i4);
        return type == 23 || type == 20 || type == 22 || type == 30 || type == 29 || type == 24 || type == 21;
    }

    public static final u0.m p(kg.e eVar, kg.c cVar) {
        j0.b bVar = new j0.b(eVar, 4);
        kotlin.jvm.internal.f0.c(1, cVar);
        u0.m mVar = u0.n.f33227a;
        return new u0.m(bVar, cVar);
    }

    public static final String q(String str, ArrayList arrayList) {
        int iIndexOf = arrayList.indexOf(str);
        Integer numValueOf = Integer.valueOf(iIndexOf);
        if (iIndexOf < 0) {
            numValueOf = null;
        }
        if (numValueOf != null) {
            return (String) wf.m.n0(numValueOf.intValue() + 1, arrayList);
        }
        return null;
    }

    public static void r(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        if (Build.VERSION.SDK_INT >= 28) {
            a3.e.o(textView, i4);
            return;
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.top : fontMetricsInt.ascent;
        if (i4 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), i4 + i10, textView.getPaddingRight(), textView.getPaddingBottom());
        }
    }

    public static void s(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        Paint.FontMetricsInt fontMetricsInt = textView.getPaint().getFontMetricsInt();
        int i10 = textView.getIncludeFontPadding() ? fontMetricsInt.bottom : fontMetricsInt.descent;
        if (i4 > Math.abs(i10)) {
            textView.setPadding(textView.getPaddingLeft(), textView.getPaddingTop(), textView.getPaddingRight(), i4 - i10);
        }
    }

    public static void t(TextView textView, int i4) {
        if (i4 < 0) {
            throw new IllegalArgumentException();
        }
        int fontMetricsInt = textView.getPaint().getFontMetricsInt(null);
        if (i4 != fontMetricsInt) {
            textView.setLineSpacing(i4 - fontMetricsInt, 1.0f);
        }
    }

    public static int u(Activity activity, int i4) {
        return (int) ((i4 * activity.getResources().getDisplayMetrics().density) + 0.5f);
    }

    public static boolean v(int i4) {
        ul ulVar = yl.E4;
        v7.r rVar = v7.r.f34166e;
        if (((Boolean) rVar.f34169c.a(ulVar)).booleanValue()) {
            return ((Boolean) rVar.f34169c.a(yl.F4)).booleanValue() || i4 <= 15299999;
        }
        return true;
    }

    public static int w(Activity activity) {
        return u(activity, activity.getResources().getConfiguration().screenHeightDp);
    }

    /* JADX WARN: Code duplicated, block: B:30:0x0115  */
    /* JADX WARN: Code duplicated, block: B:34:0x0122  */
    /* JADX WARN: Code duplicated, block: B:44:0x0137  */
    /* JADX WARN: Code duplicated, block: B:46:0x013f  */
    /* JADX WARN: Code duplicated, block: B:48:0x0145 A[Catch: JSONException -> 0x0135, TRY_LEAVE, TryCatch #1 {JSONException -> 0x0135, blocks: (B:31:0x0117, B:40:0x0131, B:48:0x0145, B:47:0x0141), top: B:69:0x0117 }] */
    /* JADX WARN: Code duplicated, block: B:55:0x0168 A[Catch: Exception -> 0x0183, TRY_LEAVE, TryCatch #7 {Exception -> 0x0183, blocks: (B:53:0x0162, B:55:0x0168), top: B:74:0x0162 }] */
    /* JADX WARN: Code duplicated, block: B:67:0x019a A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:74:0x0162 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:0x00f7 A[EXC_TOP_SPLITTER, SYNTHETIC] */
    public static JSONObject x(Context context, View view) {
        int i4;
        ViewParent parent;
        String str;
        ViewGroup.LayoutParams layoutParams;
        int iHashCode;
        JSONObject jSONObjectG;
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            int i10 = 1;
            try {
                int[] iArr = new int[2];
                view.getLocationOnScreen(iArr);
                int[] iArr2 = {view.getMeasuredWidth(), view.getMeasuredHeight()};
                ViewParent parent2 = view.getParent();
                while (parent2 instanceof ViewGroup) {
                    ViewGroup viewGroup = (ViewGroup) parent2;
                    i4 = i10;
                    try {
                        iArr2[0] = Math.min(viewGroup.getMeasuredWidth(), iArr2[0]);
                        iArr2[i4] = Math.min(viewGroup.getMeasuredHeight(), iArr2[i4]);
                        parent2 = parent2.getParent();
                        i10 = i4;
                    } catch (Exception unused) {
                        int i11 = z7.z.f37050b;
                        a8.m.f("Unable to get native ad view bounding box");
                        parent = view.getParent();
                        if (parent != null) {
                            try {
                                str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
                            } catch (IllegalAccessException e10) {
                                e = e10;
                                int i12 = z7.z.f37050b;
                                a8.m.d("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            } catch (NoSuchMethodException unused2) {
                                str = "";
                            } catch (SecurityException e11) {
                                e = e11;
                                int i13 = z7.z.f37050b;
                                a8.m.d("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            } catch (InvocationTargetException e12) {
                                e = e12;
                                int i14 = z7.z.f37050b;
                                a8.m.d("Cannot access method getTemplateTypeName: ", e);
                                str = "";
                            }
                        } else {
                            str = "";
                        }
                        iHashCode = str.hashCode();
                        if (iHashCode != -2066603854) {
                            if (iHashCode != 2019754500) {
                                jSONObject.put("native_template_type", 0);
                            } else {
                                jSONObject.put("native_template_type", 2);
                            }
                        } else if (str.equals("small_template")) {
                            jSONObject.put("native_template_type", i4);
                        } else {
                            jSONObject.put("native_template_type", 0);
                        }
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15233u9)).booleanValue()) {
                            try {
                                layoutParams = view.getLayoutParams();
                                if (layoutParams != null) {
                                    jSONObject.put("view_width_layout_type", H(layoutParams.width) - 1);
                                    jSONObject.put("view_height_layout_type", H(layoutParams.height) - 1);
                                }
                            } catch (Exception unused3) {
                                z7.z.k("Unable to get native ad view layout types");
                            }
                        }
                        if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15299y9)).booleanValue()) {
                            try {
                                jSONObject.put("alpha", view.getAlpha());
                            } catch (JSONException e13) {
                                int i15 = z7.z.f37050b;
                                a8.m.d("Could not log container view alpha signal to JSON", e13);
                            }
                        }
                        return jSONObject;
                    }
                }
                i4 = i10;
                JSONObject jSONObject2 = new JSONObject();
                int measuredWidth = view.getMeasuredWidth();
                v7.p pVar = v7.p.f34156g;
                a8.f fVar = pVar.f34157a;
                a8.f fVar2 = pVar.f34157a;
                jSONObject2.put("width", fVar.h(context, measuredWidth));
                jSONObject2.put("height", fVar2.h(context, view.getMeasuredHeight()));
                jSONObject2.put("x", fVar2.h(context, iArr[0]));
                jSONObject2.put("y", fVar2.h(context, iArr[i4]));
                jSONObject2.put("maximum_visible_width", fVar2.h(context, iArr2[0]));
                jSONObject2.put("maximum_visible_height", fVar2.h(context, iArr2[i4]));
                jSONObject2.put("relative_to", "window");
                jSONObject.put("frame", jSONObject2);
                Rect rect = new Rect();
                if (view.getGlobalVisibleRect(rect)) {
                    jSONObjectG = G(context, rect);
                } else {
                    JSONObject jSONObject3 = new JSONObject();
                    jSONObject3.put("width", 0);
                    jSONObject3.put("height", 0);
                    jSONObject3.put("x", fVar2.h(context, iArr[0]));
                    jSONObject3.put("y", fVar2.h(context, iArr[i4]));
                    jSONObject3.put("relative_to", "window");
                    jSONObjectG = jSONObject3;
                }
                jSONObject.put("visible_bounds", jSONObjectG);
            } catch (Exception unused4) {
                i4 = i10;
            }
            parent = view.getParent();
            if (parent != null) {
                str = (String) parent.getClass().getMethod("getTemplateTypeName", null).invoke(parent, null);
            } else {
                str = "";
            }
            try {
                iHashCode = str.hashCode();
                if (iHashCode != -2066603854) {
                    if (iHashCode != 2019754500 && str.equals("medium_template")) {
                        jSONObject.put("native_template_type", 2);
                    } else {
                        jSONObject.put("native_template_type", 0);
                    }
                } else if (str.equals("small_template")) {
                    jSONObject.put("native_template_type", i4);
                } else {
                    jSONObject.put("native_template_type", 0);
                }
            } catch (JSONException e14) {
                int i16 = z7.z.f37050b;
                a8.m.d("Could not log native template signal to JSON", e14);
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15233u9)).booleanValue()) {
                layoutParams = view.getLayoutParams();
                if (layoutParams != null) {
                    jSONObject.put("view_width_layout_type", H(layoutParams.width) - 1);
                    jSONObject.put("view_height_layout_type", H(layoutParams.height) - 1);
                }
            }
            if (((Boolean) v7.r.f34166e.f34169c.a(yl.f15299y9)).booleanValue()) {
                jSONObject.put("alpha", view.getAlpha());
            }
        }
        return jSONObject;
    }

    public static JSONObject y(View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                ul ulVar = yl.f15168q9;
                v7.r rVar = v7.r.f34166e;
                wl wlVar = rVar.f34169c;
                wl wlVar2 = rVar.f34169c;
                if (((Boolean) wlVar.a(ulVar)).booleanValue()) {
                    if (((Boolean) wlVar2.a(yl.f15185r9)).booleanValue()) {
                        z7.d0 d0Var = u7.k.C.f33309c;
                        jSONObject.put("contained_in_scroll_view", z7.d0.a(view) != 0);
                    }
                    if (((Boolean) wlVar2.a(yl.f15201s9)).booleanValue()) {
                        z7.d0 d0Var2 = u7.k.C.f33309c;
                        jSONObject.put("scroll_view_type", z7.d0.a(view));
                        return jSONObject;
                    }
                } else {
                    z7.d0 d0Var3 = u7.k.C.f33309c;
                    ViewParent parent = view.getParent();
                    while (parent != null && !(parent instanceof AdapterView)) {
                        parent = parent.getParent();
                    }
                    jSONObject.put("contained_in_scroll_view", (parent == null ? -1 : ((AdapterView) parent).getPositionForView(view)) != -1);
                }
            } catch (Exception unused) {
            }
        }
        return jSONObject;
    }

    public static JSONObject z(Context context, View view) {
        JSONObject jSONObject = new JSONObject();
        if (view != null) {
            try {
                z7.d0 d0Var = u7.k.C.f33309c;
                jSONObject.put("can_show_on_lock_screen", z7.d0.K(view));
                boolean z2 = false;
                if (context != null) {
                    Object systemService = context.getSystemService("keyguard");
                    KeyguardManager keyguardManager = (systemService == null || !(systemService instanceof KeyguardManager)) ? null : (KeyguardManager) systemService;
                    if (keyguardManager != null && keyguardManager.isKeyguardLocked()) {
                        z2 = true;
                    }
                }
                jSONObject.put("is_keyguard_locked", z2);
                return jSONObject;
            } catch (JSONException unused) {
                int i4 = z7.z.f37050b;
                a8.m.f("Unable to get lock screen information");
            }
        }
        return jSONObject;
    }

    /* JADX WARN: Code duplicated, block: B:107:0x0064 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:20:0x004a  */
    /* JADX WARN: Code duplicated, block: B:24:0x0057  */
    /* JADX WARN: Code duplicated, block: B:26:0x005b A[LOOP:2: B:23:0x0055->B:26:0x005b, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:31:0x006d  */
    /* JADX WARN: Code duplicated, block: B:44:0x009b  */
    /* JADX WARN: Code duplicated, block: B:61:0x00dd  */
    /* JADX WARN: Code duplicated, block: B:63:0x00f1  */
    /* JADX WARN: Code duplicated, block: B:81:0x0067 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:84:0x0050 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:85:0x0093 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:86:0x008e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:87:0x00d9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:88:0x00d4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:93:0x006b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:97:0x0097 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:98:0x0132 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:99:0x012d A[SYNTHETIC] */
    public final String c(byte[] bArr, int i4, int i10) {
        int i11;
        byte b10;
        int i12;
        byte b11;
        byte b12;
        byte b13;
        switch (this.f1340a) {
            case 0:
                if ((i4 | i10 | ((bArr.length - i4) - i10)) < 0) {
                    throw new ArrayIndexOutOfBoundsException(String.format("buffer length=%d, index=%d, size=%d", Integer.valueOf(bArr.length), Integer.valueOf(i4), Integer.valueOf(i10)));
                }
                int i13 = i4 + i10;
                char[] cArr = new char[i10];
                int i14 = 0;
                while (i4 < i13) {
                    byte b14 = bArr[i4];
                    if (b14 < 0) {
                        while (i4 < i13) {
                            i11 = i4 + 1;
                            b10 = bArr[i4];
                            if (b10 < 0) {
                                i12 = i14 + 1;
                                cArr[i14] = (char) b10;
                                while (i11 < i13) {
                                    b11 = bArr[i11];
                                    if (b11 >= 0) {
                                        i11++;
                                        cArr[i12] = (char) b11;
                                        i12++;
                                    } else {
                                        i14 = i12;
                                        i4 = i11;
                                    }
                                }
                                i14 = i12;
                                i4 = i11;
                            } else if (b10 < -32) {
                                if (i11 < i13) {
                                    throw a0.a();
                                }
                                i4 += 2;
                                byte b15 = bArr[i11];
                                int i15 = i14 + 1;
                                if (b10 >= -62 || a2.h(b15)) {
                                    throw a0.a();
                                }
                                cArr[i14] = (char) ((b15 & 63) | ((b10 & 31) << 6));
                                i14 = i15;
                            } else {
                                if (b10 >= -16) {
                                    if (i11 < i13 - 2) {
                                        throw a0.a();
                                    }
                                    b13 = bArr[i11];
                                    int i16 = i4 + 3;
                                    byte b16 = bArr[i4 + 2];
                                    i4 += 4;
                                    byte b17 = bArr[i16];
                                    int i17 = i14 + 1;
                                    if (!a2.h(b13)) {
                                        if ((((b13 + 112) + (b10 << 28)) >> 30) != 0 && !a2.h(b16) && !a2.h(b17)) {
                                            int i18 = ((b13 & 63) << 12) | ((b10 & 7) << 18) | ((b16 & 63) << 6) | (b17 & 63);
                                            cArr[i14] = (char) ((i18 >>> 10) + 55232);
                                            cArr[i17] = (char) ((i18 & 1023) + 56320);
                                            i14 += 2;
                                        }
                                    }
                                    throw a0.a();
                                }
                                if (i11 < i13 - 1) {
                                    throw a0.a();
                                }
                                int i19 = i4 + 2;
                                b12 = bArr[i11];
                                i4 += 3;
                                byte b18 = bArr[i19];
                                int i20 = i14 + 1;
                                if (!a2.h(b12) || ((b10 == -32 && b12 < -96) || ((b10 == -19 && b12 >= -96) || a2.h(b18)))) {
                                    throw a0.a();
                                }
                                cArr[i14] = (char) (((b12 & 63) << 6) | ((b10 & 15) << 12) | (b18 & 63));
                                i14 = i20;
                            }
                        }
                        return new String(cArr, 0, i14);
                    }
                    i4++;
                    cArr[i14] = (char) b14;
                    i14++;
                }
                while (i4 < i13) {
                    i11 = i4 + 1;
                    b10 = bArr[i4];
                    if (b10 < 0) {
                        if (b10 < -32) {
                            if (i11 < i13) {
                                throw a0.a();
                            }
                            i4 += 2;
                            byte b19 = bArr[i11];
                            int i110 = i14 + 1;
                            if (b10 >= -62) {
                            }
                            throw a0.a();
                        }
                        if (b10 >= -16) {
                            if (i11 < i13 - 1) {
                                throw a0.a();
                            }
                            int i111 = i4 + 2;
                            b12 = bArr[i11];
                            i4 += 3;
                            byte b110 = bArr[i111];
                            int i21 = i14 + 1;
                            if (a2.h(b12)) {
                            }
                            throw a0.a();
                        }
                        if (i11 < i13 - 2) {
                            throw a0.a();
                        }
                        b13 = bArr[i11];
                        int i112 = i4 + 3;
                        byte b111 = bArr[i4 + 2];
                        i4 += 4;
                        byte b112 = bArr[i112];
                        int i113 = i14 + 1;
                        if (!a2.h(b13)) {
                            if ((((b13 + 112) + (b10 << 28)) >> 30) != 0) {
                            }
                        }
                        throw a0.a();
                    }
                    i12 = i14 + 1;
                    cArr[i14] = (char) b10;
                    while (i11 < i13) {
                        b11 = bArr[i11];
                        if (b11 >= 0) {
                            i11++;
                            cArr[i12] = (char) b11;
                            i12++;
                        } else {
                            i14 = i12;
                            i4 = i11;
                        }
                    }
                    i14 = i12;
                    i4 = i11;
                }
                return new String(cArr, 0, i14);
            default:
                Charset charset = y.f1407a;
                String str = new String(bArr, i4, i10, charset);
                if (str.indexOf(65533) >= 0 && !Arrays.equals(str.getBytes(charset), Arrays.copyOfRange(bArr, i4, i10 + i4))) {
                    throw a0.a();
                }
                return str;
        }
    }

    public final int d(String str, byte[] bArr, int i4, int i10) {
        int i11;
        int i12;
        char cCharAt;
        long j;
        char c10;
        long j10;
        long j11;
        char c11;
        int i13;
        char cCharAt2;
        switch (this.f1340a) {
            case 0:
                int length = str.length();
                int i14 = i10 + i4;
                int i15 = 0;
                while (i15 < length && (i12 = i15 + i4) < i14 && (cCharAt = str.charAt(i15)) < 128) {
                    bArr[i12] = (byte) cCharAt;
                    i15++;
                }
                if (i15 == length) {
                    return i4 + length;
                }
                int i16 = i4 + i15;
                while (i15 < length) {
                    char cCharAt3 = str.charAt(i15);
                    if (cCharAt3 < 128 && i16 < i14) {
                        bArr[i16] = (byte) cCharAt3;
                        i16++;
                    } else if (cCharAt3 < 2048 && i16 <= i14 - 2) {
                        int i17 = i16 + 1;
                        bArr[i16] = (byte) ((cCharAt3 >>> 6) | 960);
                        i16 += 2;
                        bArr[i17] = (byte) ((cCharAt3 & '?') | 128);
                    } else {
                        if ((cCharAt3 >= 55296 && 57343 >= cCharAt3) || i16 > i14 - 3) {
                            if (i16 > i14 - 4) {
                                if (55296 <= cCharAt3 && cCharAt3 <= 57343 && ((i11 = i15 + 1) == str.length() || !Character.isSurrogatePair(cCharAt3, str.charAt(i11)))) {
                                    throw new m1(i15, length);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt3 + " at index " + i16);
                            }
                            int i18 = i15 + 1;
                            if (i18 != str.length()) {
                                char cCharAt4 = str.charAt(i18);
                                if (Character.isSurrogatePair(cCharAt3, cCharAt4)) {
                                    int codePoint = Character.toCodePoint(cCharAt3, cCharAt4);
                                    bArr[i16] = (byte) ((codePoint >>> 18) | 240);
                                    bArr[i16 + 1] = (byte) (((codePoint >>> 12) & 63) | 128);
                                    int i19 = i16 + 3;
                                    bArr[i16 + 2] = (byte) (((codePoint >>> 6) & 63) | 128);
                                    i16 += 4;
                                    bArr[i19] = (byte) ((codePoint & 63) | 128);
                                    i15 = i18;
                                } else {
                                    i15 = i18;
                                }
                            }
                            throw new m1(i15 - 1, length);
                        }
                        bArr[i16] = (byte) ((cCharAt3 >>> '\f') | 480);
                        int i20 = i16 + 2;
                        bArr[i16 + 1] = (byte) (((cCharAt3 >>> 6) & 63) | 128);
                        i16 += 3;
                        bArr[i20] = (byte) ((cCharAt3 & '?') | 128);
                    }
                    i15++;
                }
                return i16;
            default:
                long j12 = i4;
                long j13 = ((long) i10) + j12;
                int length2 = str.length();
                if (length2 > i10 || bArr.length - i10 < i4) {
                    throw new ArrayIndexOutOfBoundsException("Failed writing " + str.charAt(length2 - 1) + " at index " + (i4 + i10));
                }
                int i21 = 0;
                while (true) {
                    j = 1;
                    c10 = 128;
                    if (i21 < length2 && (cCharAt2 = str.charAt(i21)) < 128) {
                        k1.j(bArr, j12, (byte) cCharAt2);
                        i21++;
                        j12 = 1 + j12;
                    }
                }
                if (i21 == length2) {
                    return (int) j12;
                }
                while (i21 < length2) {
                    char cCharAt5 = str.charAt(i21);
                    if (cCharAt5 < c10 && j12 < j13) {
                        k1.j(bArr, j12, (byte) cCharAt5);
                        c11 = c10;
                        j10 = j;
                        j11 = j12 + j;
                    } else if (cCharAt5 >= 2048 || j12 > j13 - 2) {
                        j10 = j;
                        if ((cCharAt5 >= 55296 && 57343 >= cCharAt5) || j12 > j13 - 3) {
                            long j14 = j12;
                            if (j14 > j13 - 4) {
                                if (55296 <= cCharAt5 && cCharAt5 <= 57343 && ((i13 = i21 + 1) == length2 || !Character.isSurrogatePair(cCharAt5, str.charAt(i13)))) {
                                    throw new m1(i21, length2);
                                }
                                throw new ArrayIndexOutOfBoundsException("Failed writing " + cCharAt5 + " at index " + j14);
                            }
                            int i22 = i21 + 1;
                            if (i22 != length2) {
                                char cCharAt6 = str.charAt(i22);
                                if (Character.isSurrogatePair(cCharAt5, cCharAt6)) {
                                    int codePoint2 = Character.toCodePoint(cCharAt5, cCharAt6);
                                    k1.j(bArr, j14, (byte) ((codePoint2 >>> 18) | 240));
                                    c11 = 128;
                                    k1.j(bArr, j14 + j10, (byte) (((codePoint2 >>> 12) & 63) | 128));
                                    k1.j(bArr, j14 + 2, (byte) (((codePoint2 >>> 6) & 63) | 128));
                                    k1.j(bArr, j14 + 3, (byte) ((codePoint2 & 63) | 128));
                                    j11 = j14 + 4;
                                    i21 = i22;
                                } else {
                                    i21 = i22;
                                }
                            }
                            throw new m1(i21 - 1, length2);
                        }
                        k1.j(bArr, j12, (byte) ((cCharAt5 >>> '\f') | 480));
                        long j15 = j12;
                        k1.j(bArr, j12 + j10, (byte) (((cCharAt5 >>> 6) & 63) | 128));
                        j11 = j15 + 3;
                        k1.j(bArr, j15 + 2, (byte) ((cCharAt5 & '?') | 128));
                        c11 = 128;
                    } else {
                        j10 = j;
                        k1.j(bArr, j12, (byte) ((cCharAt5 >>> 6) | 960));
                        k1.j(bArr, j12 + j10, (byte) ((cCharAt5 & '?') | c10));
                        j11 = j12 + 2;
                        c11 = c10;
                    }
                    i21++;
                    c10 = c11;
                    j12 = j11;
                    j = j10;
                }
                return (int) j12;
        }
    }
}
