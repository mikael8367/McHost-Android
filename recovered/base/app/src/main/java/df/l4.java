package df;

import android.content.Context;
import android.provider.Settings;
import android.system.Os;
import android.system.OsConstants;
import cf.n5;
import cf.th;
import com.fatfrog.mchost.R;
import com.google.android.gms.tasks.Task;
import com.google.firebase.auth.FirebaseAuth;
import java.io.File;
import java.io.IOException;
import java.net.InetSocketAddress;
import java.net.Socket;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.ListIterator;
import java.util.concurrent.CancellationException;
import java.util.regex.Pattern;
import okhttp3.MediaType;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.RequestBody$Companion$toRequestBody$2;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class l4 {
    public static final MediaType K;
    public static final String L;
    public final xg.h1 A;
    public final xg.s0 B;
    public volatile x3 C;
    public volatile boolean D;
    public File E;
    public long F;
    public final xg.h1 G;
    public final xg.s0 H;
    public final xg.h1 I;
    public final xg.s0 J;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final OkHttpClient f20003a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public int f20004b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public ug.b2 f20005c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public final OkHttpClient f20006d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public ug.b2 f20007e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ug.b2 f20008f;

    /* JADX INFO: renamed from: g, reason: collision with root package name */
    public m f20009g;

    /* JADX INFO: renamed from: h, reason: collision with root package name */
    public volatile v3 f20010h;

    /* JADX INFO: renamed from: i, reason: collision with root package name */
    public final xg.h1 f20011i;
    public final xg.s0 j;

    /* JADX INFO: renamed from: k, reason: collision with root package name */
    public final xg.h1 f20012k;

    /* JADX INFO: renamed from: l, reason: collision with root package name */
    public final xg.s0 f20013l;

    /* JADX INFO: renamed from: m, reason: collision with root package name */
    public final xg.h1 f20014m;

    /* JADX INFO: renamed from: n, reason: collision with root package name */
    public final xg.s0 f20015n;

    /* JADX INFO: renamed from: o, reason: collision with root package name */
    public final xg.h1 f20016o;

    /* JADX INFO: renamed from: p, reason: collision with root package name */
    public final xg.s0 f20017p;

    /* JADX INFO: renamed from: q, reason: collision with root package name */
    public final xg.h1 f20018q;

    /* JADX INFO: renamed from: r, reason: collision with root package name */
    public final xg.s0 f20019r;

    /* JADX INFO: renamed from: s, reason: collision with root package name */
    public volatile xf.b f20020s;

    /* JADX INFO: renamed from: t, reason: collision with root package name */
    public final xg.h1 f20021t;

    /* JADX INFO: renamed from: u, reason: collision with root package name */
    public final xg.s0 f20022u;

    /* JADX INFO: renamed from: v, reason: collision with root package name */
    public final xg.w0 f20023v;

    /* JADX INFO: renamed from: w, reason: collision with root package name */
    public final xg.r0 f20024w;

    /* JADX INFO: renamed from: x, reason: collision with root package name */
    public final xg.h1 f20025x;

    /* JADX INFO: renamed from: y, reason: collision with root package name */
    public final xg.s0 f20026y;

    /* JADX INFO: renamed from: z, reason: collision with root package name */
    public u3 f20027z;

    static {
        MediaType.f28972c.getClass();
        K = MediaType.Companion.a("application/json; charset=utf-8");
        L = qf.o.f30856a;
    }

    public l4(OkHttpClient client) {
        kotlin.jvm.internal.m.f(client, "client");
        this.f20003a = client;
        this.f20004b = -1;
        this.f20006d = qf.o.a(client);
        xg.h1 h1VarC = xg.k.c("Offline");
        this.f20011i = h1VarC;
        this.j = new xg.s0(h1VarC);
        xg.h1 h1VarC2 = xg.k.c(null);
        this.f20012k = h1VarC2;
        this.f20013l = new xg.s0(h1VarC2);
        xg.h1 h1VarC3 = xg.k.c(null);
        this.f20014m = h1VarC3;
        this.f20015n = new xg.s0(h1VarC3);
        xg.h1 h1VarC4 = xg.k.c(xe.l.f36001e);
        this.f20016o = h1VarC4;
        this.f20017p = new xg.s0(h1VarC4);
        xg.h1 h1VarC5 = xg.k.c(null);
        this.f20018q = h1VarC5;
        this.f20019r = new xg.s0(h1VarC5);
        ArrayList arrayListF = x9.a0.f(th.E(xe.l.f36005i));
        ArrayList arrayList = new ArrayList(wf.n.T(arrayListF, 10));
        int size = arrayListF.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListF.get(i4);
            i4++;
            xe.l lVar = (xe.l) obj;
            arrayList.add(new xe.m(lVar, true, null, lVar.f36008c));
        }
        xg.h1 h1VarC6 = xg.k.c(arrayList);
        this.f20021t = h1VarC6;
        this.f20022u = new xg.s0(h1VarC6);
        xg.w0 w0VarB = xg.k.b(0, 200, 4);
        this.f20023v = w0VarB;
        this.f20024w = new xg.r0(w0VarB);
        xg.h1 h1VarC7 = xg.k.c(Boolean.FALSE);
        this.f20025x = h1VarC7;
        this.f20026y = new xg.s0(h1VarC7);
        xg.h1 h1VarC8 = xg.k.c(null);
        this.A = h1VarC8;
        this.B = new xg.s0(h1VarC8);
        xg.h1 h1VarC9 = xg.k.c(null);
        this.G = h1VarC9;
        this.H = new xg.s0(h1VarC9);
        xg.h1 h1VarC10 = xg.k.c(null);
        this.I = h1VarC10;
        this.J = new xg.s0(h1VarC10);
    }

    public static final void A(l4 l4Var, ug.c0 c0Var, u3 u3Var) {
        ug.b2 b2Var = l4Var.f20007e;
        if (b2Var == null || !b2Var.isActive()) {
            bh.e eVar = ug.p0.f33590a;
            l4Var.f20007e = ug.e0.D(c0Var, bh.d.f2868b, null, new androidx.room.k0(l4Var, u3Var, null), 2);
        }
    }

    public static final void B(l4 l4Var, xe.l lVar, Integer num) {
        xg.h1 h1Var = l4Var.f20021t;
        Iterable<xe.m> iterable = (Iterable) h1Var.getValue();
        ArrayList arrayList = new ArrayList(wf.n.T(iterable, 10));
        for (xe.m mVarA : iterable) {
            if (kotlin.jvm.internal.m.a(mVarA.f36010a, lVar)) {
                mVarA = xe.m.a(mVarA, num);
            }
            arrayList.add(mVarA);
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        int i10 = 0;
        while (i10 < size) {
            Object obj = arrayList.get(i10);
            i10++;
            xe.m mVar = (xe.m) obj;
            if (mVar.f36011b && mVar.f36010a.f36009d != null) {
                arrayList2.add(obj);
            }
        }
        ArrayList arrayList3 = new ArrayList();
        int size2 = arrayList2.size();
        int i11 = 0;
        while (i11 < size2) {
            Object obj2 = arrayList2.get(i11);
            i11++;
            Integer num2 = ((xe.m) obj2).f36012c;
            if (num2 != null) {
                arrayList3.add(num2);
            }
        }
        Integer num3 = (Integer) wf.m.y0(arrayList3);
        ArrayList arrayList4 = new ArrayList(wf.n.T(arrayList, 10));
        int size3 = arrayList.size();
        while (i4 < size3) {
            Object obj3 = arrayList.get(i4);
            i4++;
            xe.m mVarA2 = (xe.m) obj3;
            if (kotlin.jvm.internal.m.a(mVarA2.f36010a, xe.l.f36001e)) {
                mVarA2 = xe.m.a(mVarA2, num3);
            }
            arrayList4.add(mVarA2);
        }
        h1Var.k(null, arrayList4);
    }

    /* JADX WARN: Code duplicated, block: B:16:0x0061  */
    /* JADX WARN: Code duplicated, block: B:19:0x006c  */
    /* JADX WARN: Code duplicated, block: B:21:0x0070  */
    /* JADX WARN: Code duplicated, block: B:23:0x0082 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:24:0x0083  */
    /* JADX WARN: Code duplicated, block: B:27:0x0087 A[RETURN] */
    /* JADX WARN: Code duplicated, block: B:7:0x0016  */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:20:0x006e -> B:26:0x0085). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:24:0x0083 -> B:25:0x0084). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    public static final java.lang.Object C(df.l4 r7, df.u3 r8, cg.c r9) {
        /*
            r7.getClass()
            boolean r0 = r9 instanceof df.k4
            if (r0 == 0) goto L16
            r0 = r9
            df.k4 r0 = (df.k4) r0
            int r1 = r0.C
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L16
            int r1 = r1 - r2
            r0.C = r1
            goto L1b
        L16:
            df.k4 r0 = new df.k4
            r0.<init>(r7, r9)
        L1b:
            java.lang.Object r7 = r0.f19986e
            bg.a r9 = bg.a.f2840a
            int r1 = r0.C
            r2 = 1
            if (r1 == 0) goto L3a
            if (r1 != r2) goto L32
            int r8 = r0.f19985d
            int r1 = r0.f19984c
            java.lang.String r3 = r0.f19983b
            df.u3 r4 = r0.f19982a
            cf.n5.y(r7)
            goto L84
        L32:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L3a:
            cf.n5.y(r7)
            java.lang.String r7 = r8.f20221g
            java.lang.String r1 = ":"
            java.lang.String r7 = sg.k.Q0(r7, r1)
            java.lang.CharSequence r7 = sg.k.V0(r7)
            java.lang.String r7 = r7.toString()
            r1 = 2
            char[] r1 = new char[r1]
            r1 = {x008a: FILL_ARRAY_DATA , data: [91, 93} // fill-array
            java.lang.String r7 = sg.k.W0(r7, r1)
            r1 = 0
            r3 = 12
            r6 = r3
            r3 = r7
            r7 = r8
            r8 = r1
            r1 = r6
        L5f:
            if (r8 >= r1) goto L87
            int r4 = r7.f20220f
            r5 = 1500(0x5dc, float:2.102E-42)
            java.lang.Integer r4 = K(r4, r5, r3)
            if (r4 == 0) goto L6c
            return r4
        L6c:
            r4 = 11
            if (r8 >= r4) goto L85
            r0.f19982a = r7
            r0.f19983b = r3
            r0.f19984c = r1
            r0.f19985d = r8
            r0.C = r2
            r4 = 750(0x2ee, double:3.705E-321)
            java.lang.Object r4 = ug.e0.n(r4, r0)
            if (r4 != r9) goto L83
            return r9
        L83:
            r4 = r7
        L84:
            r7 = r4
        L85:
            int r8 = r8 + r2
            goto L5f
        L87:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: df.l4.C(df.l4, df.u3, cg.c):java.lang.Object");
    }

    public static String G(Context context) throws NoSuchAlgorithmException {
        String string = Settings.Secure.getString(context.getContentResolver(), "android_id");
        if (string == null) {
            string = "";
        }
        String str = context.getPackageName() + ':' + string;
        MessageDigest messageDigest = MessageDigest.getInstance("SHA-256");
        byte[] bytes = str.getBytes(sg.a.f32172a);
        kotlin.jvm.internal.m.e(bytes, "getBytes(...)");
        byte[] bArrDigest = messageDigest.digest(bytes);
        kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
        return wf.l.N(bArrDigest, "", new n1(11), 30);
    }

    public static Integer K(int i4, int i10, String str) {
        try {
            long jCurrentTimeMillis = System.currentTimeMillis();
            Socket socket = new Socket();
            try {
                socket.connect(new InetSocketAddress(str, i4), i10);
                socket.close();
                return Integer.valueOf((int) (System.currentTimeMillis() - jCurrentTimeMillis));
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(socket, th2);
                    throw th3;
                }
            }
        } catch (Exception unused) {
            return null;
        }
    }

    public static final String a(l4 l4Var, u3 u3Var, int i4, List list) {
        StringBuilder sb2 = new StringBuilder();
        sb2.append("serverAddr = \"" + u3Var.f20217c + '\"');
        sb2.append('\n');
        sb2.append("serverPort = " + u3Var.f20218d);
        sb2.append("\ndnsServer = \"1.1.1.1\"\ntransport.tls.enable = true\n");
        StringBuilder sb3 = new StringBuilder("user = \"");
        String str = u3Var.f20215a;
        sb3.append(str);
        sb3.append('\"');
        sb2.append(sb3.toString());
        sb2.append('\n');
        sb2.append("metadatas.tunnel_id = \"" + str + '\"');
        sb2.append('\n');
        sb2.append("metadatas.token = \"" + u3Var.f20219e + '\"');
        sb2.append("\n\n[[proxies]]\n");
        sb2.append("name = \"mc-" + sg.k.T0(8, str) + '\"');
        sb2.append("\ntype = \"tcp\"\nlocalIP = \"127.0.0.1\"\n");
        sb2.append("localPort = " + i4);
        sb2.append('\n');
        sb2.append("remotePort = " + u3Var.f20220f);
        sb2.append("\ntransport.useCompression = true\n");
        Iterator it = list.iterator();
        while (it.hasNext()) {
            a1 a1Var = (a1) it.next();
            a1Var.getClass();
            sb2.append("\n[[proxies]]\n");
            StringBuilder sb4 = new StringBuilder("name = \"addon-");
            String str2 = a1Var.f19735a;
            sb4.append(str2);
            sb4.append('-');
            int i10 = a1Var.f19737c;
            sb4.append(i10);
            sb4.append('\"');
            sb2.append(sb4.toString());
            sb2.append("\ntype = \"udp\"\nlocalIP = \"127.0.0.1\"\n");
            StringBuilder sb5 = new StringBuilder("localPort = ");
            int i11 = a1Var.f19736b;
            sb5.append(i11);
            sb2.append(sb5.toString());
            sb2.append('\n');
            sb2.append("remotePort = " + i10);
            sb2.append('\n');
            sb2.append("metadatas.service = \"" + str2 + '\"');
            sb2.append('\n');
            if (kotlin.jvm.internal.m.a(str2, "geyser")) {
                sb2.append("\n[[proxies]]\n");
                sb2.append("name = \"addon-" + str2 + "-tcp-" + i10 + '\"');
                sb2.append("\ntype = \"tcp\"\nlocalIP = \"127.0.0.1\"\n");
                StringBuilder sb6 = new StringBuilder("localPort = ");
                sb6.append(i11);
                sb2.append(sb6.toString());
                sb2.append('\n');
                sb2.append("remotePort = " + i10);
                sb2.append('\n');
                sb2.append("metadatas.service = \"" + str2 + '\"');
                sb2.append('\n');
            }
        }
        return sb2.toString();
    }

    /* JADX WARN: Can't wrap try/catch for region: R(8:0|2|(2:4|(1:6)(1:7))(1:7)|8|(11:(1:(1:(1:13)(2:14|15))(3:16|42|(1:50)(1:45)))(4:17|48|18|19)|(1:28)(1:30)|29|31|(1:33)(1:34)|35|(1:37)(1:38)|39|(1:52)|42|(1:50)(1:45))(1:21)|46|22|(1:51)(2:25|44)) */
    /* JADX WARN: Code duplicated, block: B:45:0x0109  */
    /* JADX WARN: Code duplicated, block: B:50:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    /* JADX WARN: Code restructure failed: missing block: B:26:0x0093, code lost:
    
        r11 = r10;
        r10 = r4;
        r4 = r11;
        r12 = r1;
        r11 = r2;
        r2 = r5;
        r5 = r3;
     */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:45:0x0109 -> B:46:0x007c). Please report as a decompilation issue!!! */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public static final java.lang.Object b(df.l4 r17, android.content.Context r18, xe.g r19, boolean r20, xe.l r21, cg.c r22) {
        /*
            Method dump skipped, instruction units count: 273
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.l4.b(df.l4, android.content.Context, xe.g, boolean, xe.l, cg.c):java.lang.Object");
    }

    public static final /* synthetic */ v3 c(l4 l4Var) {
        return l4Var.f20010h;
    }

    public static final /* synthetic */ m d(l4 l4Var) {
        return l4Var.f20009g;
    }

    public static final /* synthetic */ ug.i1 e(l4 l4Var) {
        return l4Var.f20007e;
    }

    public static final /* synthetic */ x3 f(l4 l4Var) {
        return l4Var.C;
    }

    public static final /* synthetic */ xg.h1 g(l4 l4Var) {
        return l4Var.f20018q;
    }

    public static final /* synthetic */ xg.h1 i(l4 l4Var) {
        return l4Var.f20014m;
    }

    public static final /* synthetic */ xg.w0 j(l4 l4Var) {
        return l4Var.f20023v;
    }

    public static final /* synthetic */ xg.h1 k(l4 l4Var) {
        return l4Var.f20012k;
    }

    public static final /* synthetic */ xg.h1 l(l4 l4Var) {
        return l4Var.f20021t;
    }

    public static final /* synthetic */ xg.h1 m(l4 l4Var) {
        return l4Var.f20011i;
    }

    public static final /* synthetic */ xg.h1 n(l4 l4Var) {
        return l4Var.A;
    }

    public static final w3 o(l4 l4Var, xe.g gVar) throws Exception {
        String strG = qf.t.g(true);
        if (strG == null) {
            throw new Exception("Local network address is not available. Connect this device to Wi-Fi.");
        }
        String str = strG + ':' + gVar.f35959f;
        return new w3(xe.l.f36002f, str, new Integer(0), s.f0.o("[Network] Local Wi-Fi address is ", str, ". Players must be on the same Wi-Fi network."));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public static final Object p(l4 l4Var, Context context, xe.g gVar, cg.c cVar) throws Exception {
        d4 d4Var;
        l lVar;
        l lVar2;
        if (cVar instanceof d4) {
            d4Var = (d4) cVar;
            int i4 = d4Var.f19822d;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                d4Var.f19822d = i4 - Integer.MIN_VALUE;
            } else {
                d4Var = new d4(l4Var, cVar);
            }
        } else {
            d4Var = new d4(l4Var, cVar);
        }
        Object objI = d4Var.f19820b;
        bg.a aVar = bg.a.f2840a;
        int i10 = d4Var.f19822d;
        if (i10 == 0) {
            n5.y(objI);
            xg.h1 h1Var = l4Var.f20011i;
            h1Var.getClass();
            h1Var.k(null, "Mapping port...");
            v vVar = new v(l4Var.f20003a, new r3(l4Var, 1), 6);
            int i11 = gVar.f35959f;
            d4Var.f19822d = 1;
            objI = vVar.i(context, i11, "TCP", d4Var);
            if (objI != aVar) {
            }
            return aVar;
        }
        if (i10 == 1) {
            n5.y(objI);
        } else {
            if (i10 != 2) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            lVar2 = d4Var.f19819a;
            n5.y(objI);
        }
        lVar = lVar2;
        xe.l lVar3 = xe.l.f36003g;
        m mVar = ((k) lVar).f19962a;
        String str = mVar.f20028a;
        return new w3(lVar3, str, K(mVar.f20029b, 1500, sg.k.Q0(str, ":")), l.c.m(new StringBuilder("[Network] Router port forwarding is active at "), mVar.f20028a, '.'));
        lVar = (l) objI;
        if (!(lVar instanceof k)) {
            if (lVar instanceof j) {
                throw new Exception(((j) lVar).f19939a);
            }
            throw new bb.m(false);
        }
        k kVar = (k) lVar;
        m mVar2 = kVar.f19962a;
        l4Var.f20009g = mVar2;
        if (mVar2.f20035h > 0) {
            xg.w0 w0Var = l4Var.f20023v;
            d4Var.f19819a = kVar;
            d4Var.f19822d = 2;
            if (w0Var.emit("[Network] The router only allows temporary port forwarding; McHost renews it while the server runs.", d4Var) != aVar) {
                lVar2 = lVar;
                lVar = lVar2;
            }
            return aVar;
        }
        xe.l lVar4 = xe.l.f36003g;
        m mVar3 = ((k) lVar).f19962a;
        String str2 = mVar3.f20028a;
        return new w3(lVar4, str2, K(mVar3.f20029b, 1500, sg.k.Q0(str2, ":")), l.c.m(new StringBuilder("[Network] Router port forwarding is active at "), mVar3.f20028a, '.'));
    }

    public static final void q(l4 l4Var, String frpLine, u3 u3Var, ug.c0 c0Var) {
        a1 a1Var;
        Object next;
        l4Var.getClass();
        kotlin.jvm.internal.m.f(frpLine, "frpLine");
        if (sg.k.e0(frpLine, "server_time_expired", true)) {
            l4Var.O();
            return;
        }
        x3 x3Var = l4Var.C;
        if (x3Var == null || x3Var.f20284e) {
            ag.c cVar = null;
            if (sg.k.e0(frpLine, "addon-", true)) {
                x3 x3Var2 = l4Var.C;
                if (x3Var2 != null) {
                    Iterator it = x3Var2.f20283d.iterator();
                    do {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                    } while (!kotlin.jvm.internal.m.a(((a1) next).f19735a, "simple-voice-chat"));
                    a1Var = (a1) next;
                } else {
                    a1Var = null;
                }
                if (x3Var2 == null || a1Var == null) {
                    return;
                }
                if (sg.k.e0(frpLine, "addon-" + a1Var.f19735a + '-' + a1Var.f19737c, false) && sg.k.e0(frpLine, "start proxy success", true)) {
                    xg.h1 h1Var = l4Var.A;
                    b1 b1Var = new b1(x3Var2.f20280a, c1.f19784d);
                    h1Var.getClass();
                    h1Var.k(null, b1Var);
                    l4Var.f20023v.e("[Plugin network] UDP relay connected.");
                    return;
                }
                return;
            }
            if (!sg.k.e0(frpLine, "start proxy success", true)) {
                if (sg.k.e0(frpLine, "login to server failed", true)) {
                    xg.h1 h1Var2 = l4Var.f20011i;
                    h1Var2.getClass();
                    h1Var2.k(null, "Auth Error");
                    return;
                } else {
                    if (sg.k.e0(frpLine, "port", true) && sg.k.e0(frpLine, "already", true)) {
                        xg.h1 h1Var3 = l4Var.f20011i;
                        h1Var3.getClass();
                        h1Var3.k(null, "Port Busy");
                        return;
                    }
                    return;
                }
            }
            ug.b2 b2Var = l4Var.f20008f;
            if (b2Var == null || !b2Var.isActive()) {
                xg.h1 h1Var4 = l4Var.f20011i;
                h1Var4.getClass();
                h1Var4.k(null, "Checking player port...");
                ug.b2 b2Var2 = l4Var.f20008f;
                if (b2Var2 != null) {
                    b2Var2.cancel(null);
                }
                bh.e eVar = ug.p0.f33590a;
                l4Var.f20008f = ug.e0.D(c0Var, bh.d.f2868b, null, new a0.j(l4Var, u3Var, c0Var, cVar, 18), 2);
            }
        }
    }

    public static final String r(l4 l4Var, String str) {
        u3 u3Var;
        u3 u3Var2 = l4Var.f20027z;
        String str2 = null;
        String str3 = u3Var2 != null ? u3Var2.f20219e : null;
        x3 x3Var = l4Var.C;
        if (x3Var != null && (u3Var = x3Var.f20282c) != null) {
            str2 = u3Var.f20219e;
        }
        ArrayList arrayListH = wf.l.H(new String[]{str3, str2});
        ArrayList arrayList = new ArrayList();
        int size = arrayListH.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayListH.get(i4);
            i4++;
            if (!sg.k.s0((String) obj)) {
                arrayList.add(obj);
            }
        }
        Iterator it = wf.m.f0(arrayList).iterator();
        while (it.hasNext()) {
            str = sg.r.V(str, (String) it.next(), "<redacted-token>");
        }
        Pattern patternCompile = Pattern.compile("(?i)(metadatas\\.token\\s*=\\s*\")[^\"]+(\")");
        kotlin.jvm.internal.m.e(patternCompile, "compile(...)");
        String strReplaceAll = patternCompile.matcher(str).replaceAll("$1<redacted-token>$2");
        kotlin.jvm.internal.m.e(strReplaceAll, "replaceAll(...)");
        Pattern patternCompile2 = Pattern.compile("(?i)(token[\"']?\\s*[:=]\\s*[\"']?)[^\"',\\s]+");
        kotlin.jvm.internal.m.e(patternCompile2, "compile(...)");
        String strReplaceAll2 = patternCompile2.matcher(strReplaceAll).replaceAll("$1<redacted-token>");
        kotlin.jvm.internal.m.e(strReplaceAll2, "replaceAll(...)");
        Pattern patternCompile3 = Pattern.compile("(?i)(authorization:\\s*bearer\\s+)[^,\\s]+");
        kotlin.jvm.internal.m.e(patternCompile3, "compile(...)");
        String strReplaceAll3 = patternCompile3.matcher(strReplaceAll2).replaceAll("$1<redacted-token>");
        kotlin.jvm.internal.m.e(strReplaceAll3, "replaceAll(...)");
        return strReplaceAll3;
    }

    public static final void s(l4 l4Var) {
        u3 u3Var = l4Var.f20027z;
        if (u3Var == null) {
            return;
        }
        l4Var.f20027z = null;
        l4Var.P(u3Var);
    }

    public static final void t(l4 l4Var, File file) {
        try {
            file.setReadable(false, false);
        } catch (Throwable th2) {
            n5.i(th2);
        }
        try {
            file.setWritable(false, false);
        } catch (Throwable th3) {
            n5.i(th3);
        }
        try {
            file.setExecutable(false, false);
        } catch (Throwable th4) {
            n5.i(th4);
        }
        try {
            file.setReadable(true, true);
        } catch (Throwable th5) {
            n5.i(th5);
        }
        try {
            file.setWritable(true, true);
        } catch (Throwable th6) {
            n5.i(th6);
        }
        try {
            Os.chmod(file.getAbsolutePath(), 384);
        } catch (Throwable th7) {
            n5.i(th7);
        }
    }

    public static final xe.l u(l4 l4Var) {
        Object obj;
        xe.l lVar;
        xe.l lVar2 = (xe.l) l4Var.f20016o.getValue();
        if (!kotlin.jvm.internal.m.a(lVar2, xe.l.f36001e)) {
            return lVar2;
        }
        Iterable iterable = (Iterable) l4Var.f20021t.getValue();
        ArrayList arrayList = new ArrayList();
        for (Object obj2 : iterable) {
            xe.m mVar = (xe.m) obj2;
            if (mVar.f36011b && mVar.f36010a.f36009d != null && mVar.f36012c != null) {
                arrayList.add(obj2);
            }
        }
        Iterator it = arrayList.iterator();
        if (it.hasNext()) {
            Object next = it.next();
            if (it.hasNext()) {
                Integer num = ((xe.m) next).f36012c;
                int iIntValue = num != null ? num.intValue() : Integer.MAX_VALUE;
                do {
                    Object next2 = it.next();
                    Integer num2 = ((xe.m) next2).f36012c;
                    int iIntValue2 = num2 != null ? num2.intValue() : Integer.MAX_VALUE;
                    if (iIntValue > iIntValue2) {
                        next = next2;
                        iIntValue = iIntValue2;
                    }
                } while (it.hasNext());
            }
            obj = next;
        } else {
            obj = null;
        }
        xe.m mVar2 = (xe.m) obj;
        return (mVar2 == null || (lVar = mVar2.f36010a) == null) ? xe.l.f36005i : lVar;
    }

    public static final /* synthetic */ void v(l4 l4Var, u3 u3Var) {
        l4Var.f20027z = u3Var;
    }

    public static final /* synthetic */ void w(l4 l4Var) {
        l4Var.f20007e = null;
    }

    public static final /* synthetic */ void x(l4 l4Var, int i4) {
        l4Var.f20004b = i4;
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object D(cg.c cVar) {
        z3 z3Var;
        if (cVar instanceof z3) {
            z3Var = (z3) cVar;
            int i4 = z3Var.f20313c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                z3Var.f20313c = i4 - Integer.MIN_VALUE;
            } else {
                z3Var = new z3(this, cVar);
            }
        } else {
            z3Var = new z3(this, cVar);
        }
        Object objQ = z3Var.f20311a;
        bg.a aVar = bg.a.f2840a;
        int i10 = z3Var.f20313c;
        boolean zBooleanValue = true;
        try {
            try {
                if (i10 == 0) {
                    n5.y(objQ);
                    a0.k kVar = new a0.k(this, (ag.c) null, 28);
                    z3Var.f20313c = 1;
                    objQ = ug.e0.Q(5000L, kVar, z3Var);
                    if (objQ == aVar) {
                        return aVar;
                    }
                } else {
                    if (i10 != 1) {
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }
                    n5.y(objQ);
                }
                zBooleanValue = ((Boolean) objQ).booleanValue();
            } catch (ug.f2 | Exception unused) {
            }
            ug.e0.o(z3Var.getContext());
            return Boolean.valueOf(zBooleanValue);
        } catch (CancellationException e10) {
            throw e10;
        }
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0017  */
    public final Object E(Context context, xe.g gVar, boolean z2, xe.l lVar, cg.c cVar) {
        a4 a4Var;
        Request.Builder builder;
        StringBuilder sb2;
        String str;
        xe.l lVar2;
        Request.Builder builder2;
        Object objI;
        Object objI2;
        if (cVar instanceof a4) {
            a4Var = (a4) cVar;
            int i4 = a4Var.D;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a4Var.D = i4 - Integer.MIN_VALUE;
            } else {
                a4Var = new a4(this, cVar);
            }
        } else {
            a4Var = new a4(this, cVar);
        }
        Object objH = a4Var.f19754f;
        Object obj = bg.a.f2840a;
        int i10 = a4Var.D;
        if (i10 == 0) {
            n5.y(objH);
            RequestBody.Companion companion = RequestBody.f29026a;
            JSONObject jSONObjectPut = new JSONObject().put("userId", "device-".concat(sg.k.T0(12, gVar.f35954a))).put("serverId", gVar.f35954a).put("deviceId", G(context)).put("premium", z2);
            String str2 = lVar.f36009d;
            if (str2 == null) {
                str2 = "auto";
            }
            String string = jSONObjectPut.put("region", str2).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            MediaType mediaType = K;
            companion.getClass();
            RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaType);
            builder = new Request.Builder();
            builder.g(L + "/claim");
            builder.f(requestBody$Companion$toRequestBody$2B);
            builder.d("Content-Type", "application/json");
            sb2 = new StringBuilder();
            sb2.append("Bearer ");
            a4Var.f19749a = lVar;
            a4Var.f19750b = builder;
            a4Var.f19751c = builder;
            str = "Authorization";
            a4Var.f19752d = "Authorization";
            a4Var.f19753e = sb2;
            a4Var.D = 1;
            objH = H(a4Var);
            if (objH == obj) {
                return obj;
            }
            lVar2 = lVar;
            builder2 = builder;
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            sb2 = a4Var.f19753e;
            str = a4Var.f19752d;
            builder = a4Var.f19751c;
            builder2 = a4Var.f19750b;
            lVar2 = a4Var.f19749a;
            n5.y(objH);
        }
        sb2.append((String) objH);
        builder.d(str, sb2.toString());
        Response responseA = this.f20006d.b(builder2.a()).a();
        try {
            ResponseBody responseBody = responseA.C;
            Object obj2 = null;
            String strM0 = responseBody != null ? responseBody.m0() : null;
            Object obj3 = "";
            if (strM0 == null) {
                strM0 = "";
            }
            if (!responseA.I()) {
                try {
                    objI = new JSONObject(strM0).optString("error");
                } catch (Throwable th2) {
                    objI = n5.i(th2);
                }
                if (!(objI instanceof vf.h)) {
                    obj3 = objI;
                }
                String str3 = (String) obj3;
                if (kotlin.jvm.internal.m.a(str3, "UPDATE_REQUIRED")) {
                    String str4 = "Update McHost to the newest version to keep playing over the internet.";
                    Context context2 = qf.c.f30553c;
                    if (context2 != null) {
                        try {
                            objI2 = context2.getString(R.string.win_update_required);
                        } catch (Throwable th3) {
                            objI2 = n5.i(th3);
                        }
                        if (!(objI2 instanceof vf.h)) {
                            obj2 = objI2;
                        }
                        String str5 = (String) obj2;
                        if (str5 != null) {
                            str4 = str5;
                        }
                    }
                    throw new Exception(str4);
                }
                kotlin.jvm.internal.m.c(str3);
                if (str3.equals("SERVER_TIME_LEASE_REQUIRED")) {
                    O();
                    throw new Exception("Server time lease required");
                }
                if (str3.equals("premium_server_already_running") || str3.equals("tunnel_limit_reached")) {
                    throw new Exception("This account has reached its running-server limit. Stop another server and try again.");
                }
                if (responseA.f29035d != 409 && !str3.equals("no_free_ports") && !str3.equals("capacity_busy")) {
                    throw new Exception("Allocator claim failed: " + responseA.f29035d);
                }
                throw new t3("Relay capacity busy");
            }
            JSONObject jSONObject = new JSONObject(strM0);
            xe.l lVar3 = xe.l.f36001e;
            String str6 = lVar2.f36009d;
            if (str6 == null) {
                str6 = "eu";
            }
            String strOptString = jSONObject.optString("region", str6);
            Iterable iterable = (Iterable) this.f20021t.getValue();
            ArrayList arrayList = new ArrayList(wf.n.T(iterable, 10));
            Iterator it = iterable.iterator();
            while (it.hasNext()) {
                arrayList.add(((xe.m) it.next()).f36010a);
            }
            xe.l lVarE = x9.a0.e(strOptString, wf.m.B0(arrayList, lVar2));
            int i11 = jSONObject.getInt("remotePort");
            String string2 = jSONObject.getString("tunnelId");
            kotlin.jvm.internal.m.e(string2, "getString(...)");
            String string3 = jSONObject.getString("host");
            kotlin.jvm.internal.m.e(string3, "getString(...)");
            int i12 = jSONObject.getInt("serverPort");
            String string4 = jSONObject.getString("token");
            kotlin.jvm.internal.m.e(string4, "getString(...)");
            String string5 = jSONObject.getString("publicAddress");
            kotlin.jvm.internal.m.e(string5, "getString(...)");
            String string6 = sg.k.V0(string5).toString();
            if (!sg.k.s0(string6)) {
                if (sg.r.a0(sg.k.M0(':', string6, "")) == null && i11 != 25565) {
                    string6 = string6 + ':' + i11;
                }
            }
            u3 u3Var = new u3(string2, lVarE, string3, i12, string4, i11, string6, jSONObject.optInt("heartbeatIntervalSeconds", 30));
            responseA.close();
            return u3Var;
        } catch (Throwable th4) {
            try {
                throw th4;
            } catch (Throwable th5) {
                v6.a.e(responseA, th4);
                throw th5;
            }
        }
    }

    public final List F() {
        xf.b bVar = this.f20020s;
        if (bVar != null) {
            return bVar;
        }
        return th.E(new y3(xe.l.f36005i, sg.k.Q0(sg.k.Q0(sg.k.B0(sg.k.B0(L, "https://"), "http://"), "/"), ":"), 7000));
    }

    /* JADX WARN: Code duplicated, block: B:7:0x0013  */
    public final Object H(cg.c cVar) throws Exception {
        c4 c4Var;
        if (cVar instanceof c4) {
            c4Var = (c4) cVar;
            int i4 = c4Var.f19797c;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                c4Var.f19797c = i4 - Integer.MIN_VALUE;
            } else {
                c4Var = new c4(this, cVar);
            }
        } else {
            c4Var = new c4(this, cVar);
        }
        Object objD = c4Var.f19795a;
        bg.a aVar = bg.a.f2840a;
        int i10 = c4Var.f19797c;
        if (i10 == 0) {
            n5.y(objD);
            ab.d dVar = FirebaseAuth.getInstance().f18329f;
            if (dVar == null) {
                throw new IllegalStateException("Google sign-in is required before opening a public tunnel.");
            }
            Task taskE = dVar.e(false);
            kotlin.jvm.internal.m.e(taskE, "getIdToken(...)");
            c4Var.f19797c = 1;
            objD = s5.r.d(taskE, c4Var);
            if (objD == aVar) {
                return aVar;
            }
        } else {
            if (i10 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            n5.y(objD);
        }
        String str = ((za.k) objD).f37080a;
        if (str != null) {
            return str;
        }
        throw new IllegalStateException("Firebase did not return an ID token.");
    }

    public final xg.s0 I() {
        return this.f20017p;
    }

    public final boolean J() {
        ug.b2 b2Var = this.f20005c;
        return ((b2Var == null || b2Var.isCompleted()) && this.f20004b <= 0 && this.f20009g == null && this.f20027z == null && this.f20012k.getValue() == null && kotlin.jvm.internal.m.a(this.f20011i.getValue(), "Offline")) ? false : true;
    }

    /* JADX WARN: Code duplicated, block: B:46:0x0145  */
    /* JADX WARN: Code duplicated, block: B:52:0x0177  */
    /* JADX WARN: Code duplicated, block: B:57:0x018b  */
    /* JADX WARN: Code duplicated, block: B:58:0x0190  */
    /* JADX WARN: Code duplicated, block: B:60:0x0194  */
    /* JADX WARN: Code duplicated, block: B:74:0x0208 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:76:? A[LOOP:0: B:44:0x013f->B:76:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:78:0x017f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:7:0x0019  */
    /* JADX WARN: Code duplicated, block: B:80:0x0171 A[SYNTHETIC] */
    /* JADX WARN: Code restructure failed: missing block: B:62:0x01b0, code lost:
    
        if (r2.emit(r1, r3) == r4) goto L68;
     */
    /* JADX WARN: Code restructure failed: missing block: B:67:0x0206, code lost:
    
        if (r1.emit(r2, r3) == r4) goto L68;
     */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r16v0 */
    /* JADX WARN: Type inference failed for: r16v1 */
    /* JADX WARN: Type inference failed for: r16v2 */
    /* JADX WARN: Type inference failed for: r16v3 */
    /* JADX WARN: Type inference failed for: r16v4, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r16v5 */
    /* JADX WARN: Type inference failed for: r16v6 */
    /* JADX WARN: Type inference failed for: r16v7 */
    /* JADX WARN: Type inference failed for: r1v12, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r1v22, types: [java.util.Iterator] */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.lang.Object, xg.h1] */
    /* JADX WARN: Type inference failed for: r9v5, types: [java.util.Iterator, java.util.List, kg.c, xe.g] */
    /* JADX WARN: Type inference failed for: r9v8 */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$UnknownArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final java.lang.Object L(com.mcdroid.service.ServerService r19, xe.g r20, cg.c r21) throws java.lang.Throwable {
        /*
            Method dump skipped, instruction units count: 527
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: df.l4.L(com.mcdroid.service.ServerService, xe.g, cg.c):java.lang.Object");
    }

    public final Object M(Context context, xe.g gVar, File file, ug.c0 c0Var, boolean z2, boolean z8, boolean z10, q2 q2Var) {
        bh.e eVar = ug.p0.f33590a;
        return ug.e0.P(bh.d.f2868b, new h4(this, file, z8, z10, gVar, context, c0Var, z2, null), q2Var);
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final void N(int i4, boolean z2) {
        Iterable iterableF;
        LinkedHashMap linkedHashMap;
        Iterator it;
        Object obj;
        xe.m mVar;
        int i10;
        s1.q qVar;
        Iterable iterableF2;
        long jCurrentTimeMillis = System.currentTimeMillis();
        if (!z2 && jCurrentTimeMillis - this.F < 10000) {
            Iterable iterable = (Iterable) this.f20021t.getValue();
            if (!(iterable instanceof Collection) || !((Collection) iterable).isEmpty()) {
                Iterator it2 = iterable.iterator();
                while (it2.hasNext()) {
                    if (((xe.m) it2.next()).f36012c != null) {
                        return;
                    }
                }
            }
        }
        this.F = jCurrentTimeMillis;
        int i11 = 0;
        try {
            Request.Builder builder = new Request.Builder();
            builder.g(L + "/health");
            builder.e("GET", null);
            Response responseA = this.f20006d.b(builder.a()).a();
            try {
                if (responseA.I()) {
                    ResponseBody responseBody = responseA.C;
                    String strM0 = responseBody != null ? responseBody.m0() : null;
                    if (strM0 == null) {
                        strM0 = "";
                    }
                    JSONArray jSONArrayOptJSONArray = new JSONObject(strM0).optJSONArray("relays");
                    if (jSONArrayOptJSONArray == null) {
                        iterableF2 = F();
                    } else {
                        xf.b bVarR = th.r();
                        int length = jSONArrayOptJSONArray.length();
                        for (int i12 = 0; i12 < length; i12++) {
                            JSONObject jSONObjectOptJSONObject = jSONArrayOptJSONArray.optJSONObject(i12);
                            if (jSONObjectOptJSONObject != null) {
                                xe.l lVar = xe.l.f36001e;
                                vf.g gVarD = x9.a0.d(jSONObjectOptJSONObject);
                                if (gVarD != null) {
                                    xe.l lVar2 = (xe.l) gVarD.f34445a;
                                    vf.g gVar = (vf.g) gVarD.f34446b;
                                    if (!bVarR.isEmpty()) {
                                        ListIterator listIterator = bVarR.listIterator(0);
                                        do {
                                            qVar = (s1.q) listIterator;
                                            if (qVar.hasNext()) {
                                            }
                                        } while (!kotlin.jvm.internal.m.a(((y3) qVar.next()).f20294a, lVar2));
                                    }
                                    bVarR.add(new y3(lVar2, (String) gVar.f34445a, ((Number) gVar.f34446b).intValue()));
                                    break;
                                }
                            }
                        }
                        xf.b bVarG = th.g(bVarR);
                        boolean zIsEmpty = bVarG.isEmpty();
                        xf.b bVar = bVarG;
                        if (zIsEmpty) {
                            bVar = null;
                        }
                        if (bVar != null) {
                            this.f20020s = bVar;
                            iterableF2 = bVar;
                        } else {
                            iterableF2 = F();
                        }
                    }
                } else {
                    iterableF2 = F();
                }
                responseA.close();
                iterableF = iterableF2;
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    y3 y3Var = (y3) it.next();
                    xe.l lVar3 = y3Var.f20294a;
                    String str = y3Var.f20295b;
                    int i13 = y3Var.f20296c;
                    int i14 = i4 >= 1 ? i4 : 1;
                    int i15 = i11;
                    Integer num = null;
                    while (i15 < i14) {
                        Integer numK = K(i13, 1200, str);
                        if (numK != null) {
                            if (num != null) {
                                i10 = i11;
                                if (numK.intValue() < num.intValue()) {
                                }
                            } else {
                                i10 = i11;
                            }
                            num = numK;
                        } else {
                            i10 = i11;
                        }
                        if (i15 < i14 - 1) {
                            try {
                                Thread.sleep(180L);
                            } catch (InterruptedException unused) {
                                Thread.currentThread().interrupt();
                            }
                        }
                        i15++;
                        i11 = i10;
                    }
                    i10 = i11;
                    linkedHashMap.put(lVar3, num);
                    i11 = i10;
                }
            } catch (Throwable th2) {
                try {
                    throw th2;
                } catch (Throwable th3) {
                    v6.a.e(responseA, th2);
                    throw th3;
                }
            }
        } catch (Exception unused2) {
            iterableF = F();
        }
        int iJ0 = wf.a0.j0(wf.n.T(iterableF, 10));
        if (iJ0 < 16) {
            iJ0 = 16;
        }
        linkedHashMap = new LinkedHashMap(iJ0);
        it = iterableF.iterator();
        int i16 = i11;
        Integer num2 = (Integer) wf.m.y0(wf.m.i0(linkedHashMap.values()));
        String strG = qf.t.g(true);
        boolean z8 = strG != null ? 1 : i16;
        ArrayList arrayList = new ArrayList(wf.n.T(iterableF, 10));
        Iterator it3 = iterableF.iterator();
        while (it3.hasNext()) {
            arrayList.add(((y3) it3.next()).f20294a);
        }
        int size = arrayList.size();
        int i17 = i16;
        do {
            if (i17 >= size) {
                obj = null;
                break;
            } else {
                obj = arrayList.get(i17);
                i17++;
            }
        } while (!kotlin.jvm.internal.m.a((xe.l) obj, this.f20016o.getValue()));
        xe.l lVar4 = (xe.l) obj;
        if (lVar4 != null) {
            xg.h1 h1Var = this.f20016o;
            h1Var.getClass();
            h1Var.k(null, lVar4);
        }
        xg.h1 h1Var2 = this.f20021t;
        xe.l lVar5 = xe.l.f36001e;
        ArrayList arrayListF = x9.a0.f(arrayList);
        ArrayList arrayList2 = new ArrayList(wf.n.T(arrayListF, 10));
        int size2 = arrayListF.size();
        int i18 = i16;
        while (i18 < size2) {
            Object obj2 = arrayListF.get(i18);
            i18++;
            xe.l lVar6 = (xe.l) obj2;
            if (kotlin.jvm.internal.m.a(lVar6, xe.l.f36001e)) {
                mVar = new xe.m(lVar6, true, num2, "Lowest ping");
            } else if (kotlin.jvm.internal.m.a(lVar6, xe.l.f36002f)) {
                mVar = new xe.m(lVar6, z8, z8 != 0 ? Integer.valueOf(i16) : null, z8 != 0 ? l.c.h("Same Wi-Fi: ", strG) : "Connect to Wi-Fi");
            } else if (kotlin.jvm.internal.m.a(lVar6, xe.l.f36003g)) {
                mVar = new xe.m(lVar6, z8, null, z8 != 0 ? "Router UPnP" : "Connect to Wi-Fi");
            } else {
                mVar = new xe.m(lVar6, true, (Integer) linkedHashMap.get(lVar6), lVar6.f36008c);
            }
            arrayList2.add(mVar);
        }
        h1Var2.getClass();
        h1Var2.k(null, arrayList2);
    }

    public final void O() {
        if (this.f20025x.i(Boolean.FALSE, Boolean.TRUE)) {
            xg.h1 h1Var = this.f20011i;
            h1Var.getClass();
            h1Var.k(null, "Time Expired");
            this.f20023v.e("[Tunnel] The relay refused the address: no internet play time is left. No retries until time is added.");
            int i4 = this.f20004b;
            if (i4 > 0) {
                try {
                    Os.kill(i4, OsConstants.SIGKILL);
                } catch (Throwable th2) {
                    n5.i(th2);
                }
            }
        }
    }

    public final void P(u3 u3Var) {
        try {
            RequestBody.Companion companion = RequestBody.f29026a;
            String string = new JSONObject().put("tunnelId", u3Var.f20215a).put("token", u3Var.f20219e).toString();
            kotlin.jvm.internal.m.e(string, "toString(...)");
            MediaType mediaType = K;
            companion.getClass();
            RequestBody$Companion$toRequestBody$2 requestBody$Companion$toRequestBody$2B = RequestBody.Companion.b(string, mediaType);
            Request.Builder builder = new Request.Builder();
            builder.g(L + "/release");
            builder.f(requestBody$Companion$toRequestBody$2B);
            builder.d("Content-Type", "application/json");
            this.f20006d.b(builder.a()).a().close();
        } catch (Exception unused) {
        }
    }

    public final void Q() {
        v3 v3Var = this.f20010h;
        if (v3Var == null) {
            return;
        }
        this.f20010h = null;
        b bVar = (b) this.G.getValue();
        if (kotlin.jvm.internal.m.a(bVar != null ? bVar.f19755a : null, v3Var.f20242a)) {
            this.G.j(null);
        }
        new Thread(new androidx.room.z0(11, v3Var, this), "mchost-upnp-release").start();
    }

    public final void R() throws IOException {
        File file = this.E;
        if (file == null) {
            return;
        }
        cf.g1.q(file);
        this.E = null;
    }

    public final boolean S(xe.l route) {
        Object next;
        kotlin.jvm.internal.m.f(route, "route");
        if ((this.C != null || this.D) && !route.equals(this.f20016o.getValue())) {
            this.f20023v.e("[Plugin network] Stop the server before changing its voice relay route.");
            return false;
        }
        Iterator it = ((Iterable) this.f20021t.getValue()).iterator();
        do {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
        } while (!kotlin.jvm.internal.m.a(((xe.m) next).f36010a, route));
        xe.m mVar = (xe.m) next;
        if (mVar == null || !mVar.f36011b) {
            return false;
        }
        xg.h1 h1Var = this.f20016o;
        h1Var.getClass();
        h1Var.k(null, route);
        return true;
    }

    public final void T() {
        x3 x3Var = this.C;
        u3 u3Var = x3Var != null ? x3Var.f20282c : null;
        this.C = null;
        this.A.j(null);
        Q();
        this.G.j(null);
        this.I.j(null);
        ug.b2 b2Var = this.f20007e;
        if (b2Var != null) {
            b2Var.cancel(null);
        }
        this.f20007e = null;
        ug.b2 b2Var2 = this.f20008f;
        if (b2Var2 != null) {
            b2Var2.cancel(null);
        }
        this.f20008f = null;
        int i4 = this.f20004b;
        if (i4 > 0) {
            try {
                Os.kill(i4, OsConstants.SIGKILL);
            } catch (Exception unused) {
            }
            new Thread(new s3(i4), "mchost-frpc-reaper").start();
        }
        this.f20004b = -1;
        ug.b2 b2Var3 = this.f20005c;
        if (b2Var3 != null) {
            b2Var3.cancel(null);
        }
        u3 u3Var2 = this.f20027z;
        String str = u3Var2 != null ? u3Var2.f20215a : null;
        if (u3Var2 != null) {
            this.f20027z = null;
            P(u3Var2);
        }
        if (u3Var != null && !u3Var.f20215a.equals(str)) {
            P(u3Var);
        }
        xg.h1 h1Var = this.f20025x;
        Boolean bool = Boolean.FALSE;
        h1Var.getClass();
        h1Var.k(null, bool);
        xg.h1 h1Var2 = this.f20011i;
        h1Var2.getClass();
        h1Var2.k(null, "Offline");
        this.f20012k.j(null);
        this.f20014m.j(null);
        this.f20018q.j(null);
    }
}
