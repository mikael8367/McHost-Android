package t1;

import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.Context;
import android.os.Parcel;
import android.text.Annotation;
import android.text.SpannableString;
import android.util.Base64;
import java.util.List;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class h implements y0 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final ClipboardManager f32582a;

    public h(Context context) {
        Object systemService = context.getSystemService("clipboard");
        kotlin.jvm.internal.m.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        this.f32582a = (ClipboardManager) systemService;
    }

    /* JADX WARN: Code duplicated, block: B:37:0x00bc  */
    public final void a(a2.g gVar) {
        List list = gVar.f80b;
        wf.t tVar = wf.t.f35060a;
        List list2 = list == null ? tVar : list;
        CharSequence charSequence = gVar.f79a;
        if (!list2.isEmpty()) {
            SpannableString spannableString = new SpannableString(charSequence);
            n6.d dVar = new n6.d();
            dVar.f28400a = Parcel.obtain();
            if (list == null) {
                list = tVar;
            }
            int size = list.size();
            int i4 = 0;
            while (i4 < size) {
                a2.e eVar = (a2.e) list.get(i4);
                a2.v vVar = (a2.v) eVar.f72a;
                int i10 = eVar.f73b;
                int i11 = eVar.f74c;
                ((Parcel) dVar.f28400a).recycle();
                dVar.f28400a = Parcel.obtain();
                l2.o oVar = vVar.f126a;
                long j = vVar.f136l;
                long j10 = vVar.f133h;
                long j11 = vVar.f127b;
                int i12 = i4;
                long jB = oVar.b();
                List list3 = list;
                int i13 = size;
                long j12 = d1.u.f19349g;
                if (!d1.u.d(jB, j12)) {
                    dVar.k((byte) 1);
                    ((Parcel) dVar.f28400a).writeLong(vVar.f126a.b());
                }
                long j13 = m2.n.f28123c;
                byte b10 = 2;
                if (!m2.n.a(j11, j13)) {
                    dVar.k((byte) 2);
                    dVar.m(j11);
                }
                f2.s sVar = vVar.f128c;
                if (sVar != null) {
                    dVar.k((byte) 3);
                    ((Parcel) dVar.f28400a).writeInt(sVar.f21566a);
                }
                f2.o oVar2 = vVar.f129d;
                if (oVar2 != null) {
                    int i14 = oVar2.f21558a;
                    dVar.k((byte) 4);
                    dVar.k((i14 != 0 && i14 == 1) ? (byte) 1 : (byte) 0);
                }
                f2.p pVar = vVar.f130e;
                if (pVar != null) {
                    int i15 = pVar.f21559a;
                    dVar.k((byte) 5);
                    if (i15 == 0) {
                        b10 = 0;
                    } else if (i15 == 1) {
                        b10 = 1;
                    } else if (i15 != 2) {
                        b10 = 3;
                        if (i15 != 3) {
                            b10 = 0;
                        }
                    }
                    dVar.k(b10);
                }
                String str = vVar.f132g;
                if (str != null) {
                    dVar.k((byte) 6);
                    ((Parcel) dVar.f28400a).writeString(str);
                }
                if (!m2.n.a(j10, j13)) {
                    dVar.k((byte) 7);
                    dVar.m(j10);
                }
                l2.a aVar = vVar.f134i;
                if (aVar != null) {
                    float f10 = aVar.f26499a;
                    dVar.k((byte) 8);
                    dVar.l(f10);
                }
                l2.p pVar2 = vVar.j;
                if (pVar2 != null) {
                    dVar.k((byte) 9);
                    dVar.l(pVar2.f26525a);
                    dVar.l(pVar2.f26526b);
                }
                if (!d1.u.d(j, j12)) {
                    dVar.k((byte) 10);
                    ((Parcel) dVar.f28400a).writeLong(j);
                }
                l2.j jVar = vVar.f137m;
                if (jVar != null) {
                    dVar.k((byte) 11);
                    ((Parcel) dVar.f28400a).writeInt(jVar.f26519a);
                }
                d1.l0 l0Var = vVar.f138n;
                if (l0Var != null) {
                    dVar.k((byte) 12);
                    ((Parcel) dVar.f28400a).writeLong(l0Var.f19330a);
                    long j14 = l0Var.f19331b;
                    dVar.l(c1.c.d(j14));
                    dVar.l(c1.c.e(j14));
                    dVar.l(l0Var.f19332c);
                }
                spannableString.setSpan(new Annotation("androidx.compose.text.SpanStyle", Base64.encodeToString(((Parcel) dVar.f28400a).marshall(), 0)), i10, i11, 33);
                i4 = i12 + 1;
                list = list3;
                size = i13;
            }
            charSequence = spannableString;
        }
        this.f32582a.setPrimaryClip(ClipData.newPlainText("plain text", charSequence));
    }
}
