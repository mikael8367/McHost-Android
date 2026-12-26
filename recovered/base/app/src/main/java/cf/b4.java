package cf;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.util.Iterator;
import java.util.List;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class b4 extends cg.i implements kg.e {
    public JSONObject C;
    public String D;
    public File E;
    public File F;
    public int G;
    public int H;
    public int I;
    public final /* synthetic */ String J;
    public final /* synthetic */ String K;
    public final /* synthetic */ fe L;
    public final /* synthetic */ File M;
    public final /* synthetic */ cg.i N;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public JSONObject f3275a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public List f3276b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public JSONObject f3277c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public Iterator f3278d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public JSONObject f3279e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public JSONArray f3280f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Multi-variable type inference failed */
    public b4(String str, String str2, fe feVar, File file, kg.f fVar, ag.c cVar) {
        super(2, cVar);
        this.J = str;
        this.K = str2;
        this.L = feVar;
        this.M = file;
        this.N = (cg.i) fVar;
    }

    /* JADX WARN: Code duplicated, block: B:38:0x0192  */
    /* JADX WARN: Code duplicated, block: B:41:0x01a3  */
    /* JADX WARN: Code duplicated, block: B:43:0x01cc  */
    /* JADX WARN: Code duplicated, block: B:46:0x01fb  */
    /* JADX WARN: Code duplicated, block: B:7:0x001b  */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r13v10 */
    /* JADX WARN: Type inference failed for: r13v2 */
    /* JADX WARN: Type inference failed for: r13v3 */
    /* JADX WARN: Type inference failed for: r13v5 */
    /* JADX WARN: Type inference failed for: r13v6 */
    /* JADX WARN: Type inference failed for: r13v9 */
    /* JADX WARN: Type inference failed for: r37v0, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r42v1, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r8v5, types: [cf.z6] */
    public static final Object j(fe feVar, File file, kg.f fVar, List list, String str, String str2, String str3, long j, cg.c cVar) throws sc {
        a4 a4Var;
        String strA;
        File file2;
        List list2;
        String str4;
        String str5;
        Object obj;
        long length;
        fe feVar2;
        String str6;
        kg.f r13;
        kg.f r14;
        String str7;
        a aVar;
        String str8;
        File fileT;
        z6 r10;
        List list3;
        String str9 = str;
        if (cVar instanceof a4) {
            a4Var = (a4) cVar;
            int i4 = a4Var.G;
            if ((i4 & Integer.MIN_VALUE) != 0) {
                a4Var.G = i4 - Integer.MIN_VALUE;
            } else {
                a4Var = new a4(cVar);
            }
        } else {
            a4Var = new a4(cVar);
        }
        Object obj2 = a4Var.F;
        bg.a aVar2 = bg.a.f2840a;
        int i10 = a4Var.G;
        if (i10 != 0) {
            if (i10 == 1) {
                long j10 = a4Var.E;
                String str10 = a4Var.D;
                String str11 = a4Var.C;
                str4 = a4Var.f3200f;
                String str12 = a4Var.f3199e;
                list2 = a4Var.f3198d;
                kg.f fVar2 = (kg.f) a4Var.f3197c;
                File file3 = a4Var.f3196b;
                feVar2 = a4Var.f3195a;
                n5.y(obj2);
                str5 = str11;
                obj = obj2;
                str6 = str10;
                length = j10;
                str9 = str12;
                file2 = file3;
                r13 = fVar2;
            } else {
                if (i10 != 2) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                str7 = a4Var.f3200f;
                list3 = a4Var.f3198d;
                n5.y(obj2);
            }
            list2 = list3;
            list2.add("libraries/" + str7);
            return vf.r.f34459a;
        }
        n5.y(obj2);
        List<String> listG0 = sg.k.G0(str9, new char[]{':'}, 6);
        if (listG0.size() == 3) {
            if (!listG0.isEmpty()) {
                for (String str13 : listG0) {
                    if (x8.b.g("[A-Za-z0-9_.+-]+", "compile(...)", str13, "input", str13)) {
                    }
                }
            }
            StringBuilder sb2 = new StringBuilder();
            sb2.append(sg.r.U((String) listG0.get(0), '.', '/'));
            sb2.append('/');
            sb2.append((String) listG0.get(1));
            sb2.append('/');
            sb2.append((String) listG0.get(2));
            sb2.append('/');
            sb2.append((String) listG0.get(1));
            sb2.append('-');
            String strN = l.c.n(sb2, (String) listG0.get(2), ".jar");
            w8 w8Var = w8.f5168a;
            strA = w8.a(sg.k.Y0(str2, '/') + '/' + strN);
            if (str3 != null) {
                file2 = file;
                r14 = fVar;
                list2 = list;
                feVar2 = feVar;
                str7 = strN;
                aVar = new a("SHA-512", str3, true);
                length = j;
                str8 = str9;
                fileT = sj.t(file2, "libraries/" + str7);
                if (!fileT.exists()) {
                    ag.h context = a4Var.getContext();
                    u8 u8Var = u8.f4992b;
                    if (length < 0) {
                        length = fileT.length();
                    }
                    d.G0(fileT, new n6(u8Var, "Fabric library", str8, length, aVar, null, null, null, null, null, null, null, null, null, 16352), new z3(1, context));
                } else {
                    r10 = (z6) feVar2.f3707a;
                    a4Var.f3195a = null;
                    a4Var.f3196b = null;
                    a4Var.f3197c = null;
                    a4Var.f3198d = list2;
                    a4Var.f3199e = null;
                    a4Var.f3200f = str7;
                    a4Var.C = null;
                    a4Var.D = null;
                    a4Var.E = length;
                    a4Var.G = 2;
                    if (r10.a(length, aVar, a4Var, fileT, strA, r14) != aVar2) {
                        list3 = list2;
                        list2 = list3;
                    }
                }
                list2.add("libraries/" + str7);
                return vf.r.f34459a;
            }
            z6 z6Var = (z6) feVar.f3707a;
            String strConcat = strA.concat(".sha1");
            a4Var.f3195a = feVar;
            file2 = file;
            a4Var.f3196b = file2;
            a4Var.f3197c = (cg.i) fVar;
            list2 = list;
            a4Var.f3198d = list2;
            a4Var.f3199e = str9;
            a4Var.f3200f = strN;
            a4Var.C = strA;
            a4Var.D = AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
            a4Var.E = j;
            a4Var.G = 1;
            Object objH = z6Var.h(strConcat, 1024, a4Var);
            if (objH != aVar2) {
                str4 = strN;
                str5 = strA;
                obj = objH;
                length = j;
                feVar2 = feVar;
                str6 = AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1;
                r13 = fVar;
            }
            return aVar2;
        }
        throw new IllegalArgumentException("Unsupported Fabric library coordinate");
        a aVar3 = new a(str6, sg.k.P0(sg.k.V0((String) obj).toString(), ' '), true);
        strA = str5;
        str7 = str4;
        aVar = aVar3;
        r14 = r13;
        str8 = str9;
        fileT = sj.t(file2, "libraries/" + str7);
        if (!fileT.exists()) {
            r10 = (z6) feVar2.f3707a;
            a4Var.f3195a = null;
            a4Var.f3196b = null;
            a4Var.f3197c = null;
            a4Var.f3198d = list2;
            a4Var.f3199e = null;
            a4Var.f3200f = str7;
            a4Var.C = null;
            a4Var.D = null;
            a4Var.E = length;
            a4Var.G = 2;
            if (r10.a(length, aVar, a4Var, fileT, strA, r14) != aVar2) {
                list3 = list2;
                list2 = list3;
            }
            return aVar2;
        }
        ag.h context2 = a4Var.getContext();
        u8 u8Var2 = u8.f4992b;
        if (length < 0) {
            length = fileT.length();
        }
        d.G0(fileT, new n6(u8Var2, "Fabric library", str8, length, aVar, null, null, null, null, null, null, null, null, null, 16352), new z3(1, context2));
        list2.add("libraries/" + str7);
        return vf.r.f34459a;
    }

    /* JADX WARN: Type inference failed for: r5v0, types: [cg.i, kg.f] */
    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new b4(this.J, this.K, this.L, this.M, this.N, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((b4) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:36:0x0334  */
    /* JADX WARN: Code duplicated, block: B:38:0x035d  */
    /* JADX WARN: Code duplicated, block: B:40:0x0362  */
    /* JADX WARN: Code duplicated, block: B:44:0x03d0  */
    /* JADX WARN: Code duplicated, block: B:524:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r24v12, types: [cf.z6] */
    /* JADX WARN: Type inference failed for: r28v1 */
    /* JADX WARN: Type inference failed for: r28v2 */
    /* JADX WARN: Type inference failed for: r28v3 */
    /* JADX WARN: Type inference failed for: r28v4, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r28v5, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r28v6 */
    /* JADX WARN: Type inference failed for: r28v7 */
    /* JADX WARN: Type inference failed for: r28v8 */
    /* JADX WARN: Type inference failed for: r28v9 */
    /* JADX WARN: Type inference failed for: r3v10, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r3v11 */
    /* JADX WARN: Type inference failed for: r3v13 */
    /* JADX WARN: Type inference failed for: r3v14, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r3v15 */
    /* JADX WARN: Type inference failed for: r3v16 */
    /* JADX WARN: Type inference failed for: r3v17 */
    /* JADX WARN: Type inference failed for: r3v18 */
    /* JADX WARN: Type inference failed for: r3v19 */
    /* JADX WARN: Type inference failed for: r3v20 */
    /* JADX WARN: Type inference failed for: r3v27 */
    /* JADX WARN: Type inference failed for: r3v30 */
    /* JADX WARN: Type inference failed for: r3v31 */
    /* JADX WARN: Type inference failed for: r3v32 */
    /* JADX WARN: Type inference failed for: r3v34 */
    /* JADX WARN: Type inference failed for: r3v4, types: [kg.f] */
    /* JADX WARN: Type inference failed for: r3v57 */
    /* JADX WARN: Type inference failed for: r3v58 */
    /* JADX WARN: Type inference failed for: r3v59 */
    /* JADX WARN: Type inference failed for: r3v90 */
    /* JADX WARN: Type inference failed for: r3v91 */
    /* JADX WARN: Type inference failed for: r3v92 */
    /* JADX WARN: Type inference failed for: r3v93 */
    /* JADX WARN: Type inference failed for: r3v94 */
    /* JADX WARN: Type inference failed for: r3v95 */
    /* JADX WARN: Type inference failed for: r3v96 */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:34:0x0321 -> B:35:0x0332). Please report as a decompilation issue!!! */
    /* JADX WARN: Unsupported multi-entry loop pattern (BACK_EDGE: B:44:0x03d0 -> B:45:0x03d6). Please report as a decompilation issue!!! */
    /*  JADX ERROR: JadxOverflowException in pass: RegionMakerVisitor
        jadx.core.utils.exceptions.JadxOverflowException: Regions stack size limit reached
        	at jadx.core.utils.ErrorsCounter.addError(ErrorsCounter.java:59)
        	at jadx.core.utils.ErrorsCounter.error(ErrorsCounter.java:31)
        	at jadx.core.dex.attributes.nodes.NotificationAttrNode.addError(NotificationAttrNode.java:19)
        */
    @Override // cg.a
    public final java.lang.Object invokeSuspend(java.lang.Object r83) {
        /*
            Method dump skipped, instruction units count: 3673
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: cf.b4.invokeSuspend(java.lang.Object):java.lang.Object");
    }
}
