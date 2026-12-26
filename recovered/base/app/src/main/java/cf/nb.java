package cf;

import java.io.File;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Set;
import org.json.JSONArray;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class nb extends cg.i implements kg.e {
    public tb C;
    public wb D;
    public List E;
    public we.m F;
    public kg.h G;
    public Iterator H;
    public int I;
    public int J;
    public boolean K;
    public int L;
    public final /* synthetic */ kg.h M;
    public final /* synthetic */ File N;
    public final /* synthetic */ we.m O;
    public final /* synthetic */ n6 P;
    public final /* synthetic */ boolean Q;

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public ob f4421a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public q7 f4422b;

    /* JADX INFO: renamed from: c, reason: collision with root package name */
    public String f4423c;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public n6 f4424d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public File f4425e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public ag.h f4426f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public nb(kg.h hVar, File file, we.m mVar, n6 n6Var, boolean z2, ag.c cVar) {
        super(2, cVar);
        this.M = hVar;
        this.N = file;
        this.O = mVar;
        this.P = n6Var;
        this.Q = z2;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        return new nb(this.M, this.N, this.O, this.P, this.Q, cVar);
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        return ((nb) create((ug.c0) obj, (ag.c) obj2)).invokeSuspend(vf.r.f34459a);
    }

    /* JADX WARN: Code duplicated, block: B:102:0x0668 A[LOOP:1: B:100:0x0662->B:102:0x0668, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:104:0x06ce  */
    /* JADX WARN: Code duplicated, block: B:107:0x06e8  */
    /* JADX WARN: Code duplicated, block: B:109:0x06fe  */
    /* JADX WARN: Code duplicated, block: B:112:0x0731 A[LOOP:2: B:110:0x072b->B:112:0x0731, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:114:0x079f  */
    /* JADX WARN: Code duplicated, block: B:117:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:119:0x07d3  */
    /* JADX WARN: Code duplicated, block: B:121:0x07eb  */
    /* JADX WARN: Code duplicated, block: B:123:0x07f7 A[LOOP:3: B:122:0x07f5->B:123:0x07f7, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:125:0x0898  */
    /* JADX WARN: Code duplicated, block: B:128:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:130:0x08c6  */
    /* JADX WARN: Code duplicated, block: B:133:0x08f8 A[LOOP:4: B:131:0x08f2->B:133:0x08f8, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:135:0x095c  */
    /* JADX WARN: Code duplicated, block: B:138:0x0972  */
    /* JADX WARN: Code duplicated, block: B:140:0x0984  */
    /* JADX WARN: Code duplicated, block: B:143:0x09b1 A[LOOP:5: B:141:0x09ab->B:143:0x09b1, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:145:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:148:0x0a2b  */
    /* JADX WARN: Code duplicated, block: B:150:0x0a3d  */
    /* JADX WARN: Code duplicated, block: B:153:0x0a70 A[LOOP:6: B:151:0x0a6a->B:153:0x0a70, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:155:0x0ad4  */
    /* JADX WARN: Code duplicated, block: B:158:0x0ae6  */
    /* JADX WARN: Code duplicated, block: B:160:0x0b04  */
    /* JADX WARN: Code duplicated, block: B:163:0x0b15  */
    /* JADX WARN: Code duplicated, block: B:166:0x0b57 A[LOOP:8: B:164:0x0b51->B:166:0x0b57, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:169:0x0bee  */
    /* JADX WARN: Code duplicated, block: B:172:0x0c10  */
    /* JADX WARN: Code duplicated, block: B:174:0x0c20  */
    /* JADX WARN: Code duplicated, block: B:177:0x0c2f  */
    /* JADX WARN: Code duplicated, block: B:179:0x0c9c A[LOOP:10: B:178:0x0c9a->B:179:0x0c9c, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:182:0x0d23  */
    /* JADX WARN: Code duplicated, block: B:185:0x0d3b  */
    /* JADX WARN: Code duplicated, block: B:187:0x0d4b  */
    /* JADX WARN: Code duplicated, block: B:188:0x0d9d  */
    /* JADX WARN: Code duplicated, block: B:191:0x0db7  */
    /* JADX WARN: Code duplicated, block: B:193:0x0dc1  */
    /* JADX WARN: Code duplicated, block: B:194:0x0e24  */
    /* JADX WARN: Code duplicated, block: B:197:0x0e3c  */
    /* JADX WARN: Code duplicated, block: B:199:0x0e46  */
    /* JADX WARN: Code duplicated, block: B:200:0x0e8f  */
    /* JADX WARN: Code duplicated, block: B:203:0x0ea1  */
    /* JADX WARN: Code duplicated, block: B:205:0x0eaf  */
    /* JADX WARN: Code duplicated, block: B:206:0x0ef8  */
    /* JADX WARN: Code duplicated, block: B:209:0x0f0a  */
    /* JADX WARN: Code duplicated, block: B:211:0x0f14  */
    /* JADX WARN: Code duplicated, block: B:214:0x0f4d  */
    /* JADX WARN: Code duplicated, block: B:216:0x0f57  */
    /* JADX WARN: Code duplicated, block: B:219:0x0f90  */
    /* JADX WARN: Code duplicated, block: B:221:0x0f9a  */
    /* JADX WARN: Code duplicated, block: B:224:0x0fd3  */
    /* JADX WARN: Code duplicated, block: B:226:0x0fdd  */
    /* JADX WARN: Code duplicated, block: B:228:0x0fea  */
    /* JADX WARN: Code duplicated, block: B:230:0x100d  */
    /* JADX WARN: Code duplicated, block: B:234:0x1023  */
    /* JADX WARN: Code duplicated, block: B:236:0x102d  */
    /* JADX WARN: Code duplicated, block: B:237:0x105d  */
    /* JADX WARN: Code duplicated, block: B:240:0x106d  */
    /* JADX WARN: Code duplicated, block: B:242:0x1077  */
    /* JADX WARN: Code duplicated, block: B:245:0x10b0  */
    /* JADX WARN: Code duplicated, block: B:247:0x10ba  */
    /* JADX WARN: Code duplicated, block: B:250:0x10f3  */
    /* JADX WARN: Code duplicated, block: B:252:0x10fd  */
    /* JADX WARN: Code duplicated, block: B:255:0x1136  */
    /* JADX WARN: Code duplicated, block: B:257:0x1140  */
    /* JADX WARN: Code duplicated, block: B:259:0x114d  */
    /* JADX WARN: Code duplicated, block: B:260:0x116e  */
    /* JADX WARN: Code duplicated, block: B:264:0x1182  */
    /* JADX WARN: Code duplicated, block: B:266:0x118c  */
    /* JADX WARN: Code duplicated, block: B:268:0x1199  */
    /* JADX WARN: Code duplicated, block: B:269:0x11ba  */
    /* JADX WARN: Code duplicated, block: B:273:0x11ce  */
    /* JADX WARN: Code duplicated, block: B:275:0x11d8  */
    /* JADX WARN: Code duplicated, block: B:277:0x11e5  */
    /* JADX WARN: Code duplicated, block: B:278:0x1206  */
    /* JADX WARN: Code duplicated, block: B:282:0x121a  */
    /* JADX WARN: Code duplicated, block: B:284:0x1224  */
    /* JADX WARN: Code duplicated, block: B:286:0x1231  */
    /* JADX WARN: Code duplicated, block: B:287:0x1252  */
    /* JADX WARN: Code duplicated, block: B:291:0x1266  */
    /* JADX WARN: Code duplicated, block: B:293:0x1270  */
    /* JADX WARN: Code duplicated, block: B:296:0x12a9  */
    /* JADX WARN: Code duplicated, block: B:298:0x12b3  */
    /* JADX WARN: Code duplicated, block: B:301:0x12ec  */
    /* JADX WARN: Code duplicated, block: B:303:0x12f6  */
    /* JADX WARN: Code duplicated, block: B:306:0x132f  */
    /* JADX WARN: Code duplicated, block: B:308:0x1339  */
    /* JADX WARN: Code duplicated, block: B:311:0x1374  */
    /* JADX WARN: Code duplicated, block: B:313:0x137e  */
    /* JADX WARN: Code duplicated, block: B:314:0x13ca  */
    /* JADX WARN: Code duplicated, block: B:317:0x13dc  */
    /* JADX WARN: Code duplicated, block: B:319:0x13e6  */
    /* JADX WARN: Code duplicated, block: B:322:0x142b  */
    /* JADX WARN: Code duplicated, block: B:357:0x16b7  */
    /* JADX WARN: Code duplicated, block: B:362:0x1703  */
    /* JADX WARN: Code duplicated, block: B:364:0x170c  */
    /* JADX WARN: Code duplicated, block: B:367:0x174d  */
    /* JADX WARN: Code duplicated, block: B:370:0x1790  */
    /* JADX WARN: Code duplicated, block: B:373:0x17ab  */
    /* JADX WARN: Code duplicated, block: B:376:0x17b6  */
    /* JADX WARN: Code duplicated, block: B:379:0x17c6  */
    /* JADX WARN: Code duplicated, block: B:381:0x17dd  */
    /* JADX WARN: Code duplicated, block: B:384:0x1850  */
    /* JADX WARN: Code duplicated, block: B:396:0x188a  */
    /* JADX WARN: Code duplicated, block: B:398:0x1894  */
    /* JADX WARN: Code duplicated, block: B:400:0x189e  */
    /* JADX WARN: Code duplicated, block: B:402:0x18a8  */
    /* JADX WARN: Code duplicated, block: B:404:0x18b2  */
    /* JADX WARN: Code duplicated, block: B:406:0x18bc  */
    /* JADX WARN: Code duplicated, block: B:408:0x18c6  */
    /* JADX WARN: Code duplicated, block: B:410:0x18d0  */
    /* JADX WARN: Code duplicated, block: B:412:0x18da  */
    /* JADX WARN: Code duplicated, block: B:414:0x18e4  */
    /* JADX WARN: Code duplicated, block: B:416:0x18ee  */
    /* JADX WARN: Code duplicated, block: B:418:0x18f8  */
    /* JADX WARN: Code duplicated, block: B:420:0x1902  */
    /* JADX WARN: Code duplicated, block: B:422:0x190c  */
    /* JADX WARN: Code duplicated, block: B:424:0x1916  */
    /* JADX WARN: Code duplicated, block: B:426:0x1920  */
    /* JADX WARN: Code duplicated, block: B:428:0x192a  */
    /* JADX WARN: Code duplicated, block: B:430:0x1934  */
    /* JADX WARN: Code duplicated, block: B:432:0x193e  */
    /* JADX WARN: Code duplicated, block: B:434:0x1948  */
    /* JADX WARN: Code duplicated, block: B:436:0x1952  */
    /* JADX WARN: Code duplicated, block: B:438:0x195c  */
    /* JADX WARN: Code duplicated, block: B:440:0x1966  */
    /* JADX WARN: Code duplicated, block: B:442:0x1970  */
    /* JADX WARN: Code duplicated, block: B:444:0x197a  */
    /* JADX WARN: Code duplicated, block: B:446:0x1984  */
    /* JADX WARN: Code duplicated, block: B:448:0x198e  */
    /* JADX WARN: Code duplicated, block: B:450:0x1998  */
    /* JADX WARN: Code duplicated, block: B:452:0x19a2  */
    /* JADX WARN: Code duplicated, block: B:454:0x19ac  */
    /* JADX WARN: Code duplicated, block: B:456:0x19b6  */
    /* JADX WARN: Code duplicated, block: B:458:0x19c0  */
    /* JADX WARN: Code duplicated, block: B:45:0x0291  */
    /* JADX WARN: Code duplicated, block: B:460:0x19ca  */
    /* JADX WARN: Code duplicated, block: B:462:0x19d4  */
    /* JADX WARN: Code duplicated, block: B:464:0x19de  */
    /* JADX WARN: Code duplicated, block: B:466:0x19e6  */
    /* JADX WARN: Code duplicated, block: B:468:0x19ef  */
    /* JADX WARN: Code duplicated, block: B:46:0x0294  */
    /* JADX WARN: Code duplicated, block: B:470:0x19f8  */
    /* JADX WARN: Code duplicated, block: B:486:0x043a A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:487:0x01e4 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:491:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:492:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:493:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:49:0x02ad  */
    /* JADX WARN: Code duplicated, block: B:51:0x02d7  */
    /* JADX WARN: Code duplicated, block: B:53:0x02e8  */
    /* JADX WARN: Code duplicated, block: B:55:0x02ee  */
    /* JADX WARN: Code duplicated, block: B:58:0x0372  */
    /* JADX WARN: Code duplicated, block: B:61:0x038e A[LOOP:12: B:60:0x038c->B:61:0x038e, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:64:0x03a6  */
    /* JADX WARN: Code duplicated, block: B:67:0x03c9  */
    /* JADX WARN: Code duplicated, block: B:69:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:72:0x0433 A[LOOP:11: B:65:0x03c3->B:72:0x0433, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:77:0x0473  */
    /* JADX WARN: Code duplicated, block: B:78:0x0477  */
    /* JADX WARN: Code duplicated, block: B:81:0x0499  */
    /* JADX WARN: Code duplicated, block: B:83:0x04c7  */
    /* JADX WARN: Code duplicated, block: B:84:0x053c  */
    /* JADX WARN: Code duplicated, block: B:87:0x055a  */
    /* JADX WARN: Code duplicated, block: B:89:0x0576  */
    /* JADX WARN: Code duplicated, block: B:92:0x05aa A[LOOP:0: B:90:0x05a4->B:92:0x05aa, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:94:0x0608  */
    /* JADX WARN: Code duplicated, block: B:97:0x0624  */
    /* JADX WARN: Code duplicated, block: B:99:0x0634  */
    @Override // cg.a
    public final Object invokeSuspend(Object obj) throws Throwable {
        String str;
        String str2;
        String str3;
        File file;
        File file2;
        Object objU;
        ob obVar;
        q7 q7Var;
        String str4;
        String str5;
        q7 q7Var2;
        String str6;
        n6 n6Var;
        n6 n6VarA;
        q7 q7Var3;
        Object objA;
        nb nbVar;
        n6 n6Var2;
        ob obVar2;
        String str7;
        String strA;
        File file3;
        String str8;
        String str9;
        we.m mVar;
        n6 n6Var3;
        File file4;
        ag.h hVar;
        ob obVar3;
        q7 q7Var4;
        Object objP0;
        String str10;
        File file5;
        n6 n6Var4;
        tb tbVar;
        wb wbVar;
        List listA;
        long usableSpace;
        ArrayList arrayList;
        int size;
        long jB;
        int i4;
        q7 q7Var5;
        File file6;
        tb tbVar2;
        wb wbVar2;
        List list;
        File file7;
        String str11;
        ag.h hVar2;
        kg.h hVar3;
        int i10;
        ob obVar4;
        Iterator it;
        String str12;
        int i11;
        String str13;
        we.m mVar2;
        tc tcVar;
        Long lC;
        Long lC2;
        ag.h hVar4;
        File file8;
        q7 q7Var6;
        String str14;
        tb tbVar3;
        Object next;
        bg.a aVar;
        int i12;
        List list2;
        we.m mVar3;
        Iterator it2;
        Object objE;
        File file9;
        String strB;
        Integer numX;
        q7 q7Var7;
        List listA2;
        boolean zIsEmpty;
        String str15;
        String str16;
        String str17;
        String str18;
        String str19;
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String strB2;
        Integer numX2;
        List listA3;
        File file10;
        String str25;
        File file11;
        String str26;
        String strB3;
        Integer numX3;
        File file12;
        List listA4;
        File file13;
        String str27;
        String str28;
        String str29;
        String str30;
        String strB4;
        Integer numX4;
        List listA5;
        File file14;
        String str31;
        String str32;
        String str33;
        String str34;
        hh hhVar;
        String strB5;
        Integer numX5;
        List listA6;
        kg kgVar;
        String strB6;
        Integer numX6;
        ArrayList arrayListA0;
        String str35;
        String str36;
        String strB7;
        Integer numX7;
        List listA7;
        q7 q7Var8;
        String str37;
        String str38;
        String str39;
        String strB8;
        Integer numX8;
        File file15;
        String str40;
        List<wf> listD;
        File file16;
        String str41;
        String str42;
        String strB9;
        Integer numX9;
        File file17;
        String str43;
        List listB;
        File file18;
        String str44;
        String strB10;
        Integer numX10;
        File file19;
        String str45;
        List<wf> listB2;
        String str46;
        String str47;
        q7 q7Var9;
        String str48;
        String str49;
        String str50;
        String strB11;
        q7 q7Var10;
        Integer numX11;
        String str51;
        List listA8;
        String str52;
        String str53;
        String str54;
        String strB12;
        Integer numX12;
        String str55;
        rj rjVarD;
        String str56;
        String str57;
        String str58;
        String str59;
        String strB13;
        Integer numX13;
        u uVarE;
        String str60;
        String str61;
        String strB14;
        Integer numX14;
        vh vhVarA;
        String str62;
        String strB15;
        Integer numX15;
        m3 m3VarA;
        String str63;
        String strB16;
        Integer numX16;
        b1 b1VarB;
        String strB17;
        Integer numX17;
        hi hiVarC;
        String strB18;
        Integer numX18;
        k3 k3VarH;
        String strB19;
        Integer numX19;
        i3 i3VarC;
        String str64;
        String strB20;
        Integer numX20;
        e0 e0VarE;
        String strB21;
        Integer numX21;
        m5 m5VarC;
        String strB22;
        Integer numX22;
        z4 z4VarG;
        String strB23;
        Integer numX23;
        mj mjVarB;
        String strB24;
        Integer numX24;
        w5 w5VarA;
        String strB25;
        Integer numX25;
        oc ocVarC;
        String strB26;
        Integer numX26;
        qc qcVarE;
        String strB27;
        Integer numX27;
        f1 f1VarA;
        String strB28;
        Integer numX28;
        d1 d1VarC;
        String strB29;
        Integer numX29;
        s5 s5VarB;
        String strB30;
        Integer numX30;
        i5 i5VarE;
        String strB31;
        Integer numX31;
        gj gjVarB;
        String strB32;
        Integer numX32;
        lc lcVarA;
        String str65;
        String strB33;
        Integer numX33;
        m0 m0VarA;
        File file20;
        n6 n6Var5;
        ag.h hVar5;
        bg.a aVar2;
        String str66;
        boolean z2;
        ob obVar5;
        File file21;
        File file22;
        File file23;
        File file24;
        File file25;
        JSONArray jSONArray;
        Iterator it3;
        JSONArray jSONArray2;
        ArrayList arrayList2;
        int size2;
        int i13;
        JSONArray jSONArray3;
        JSONArray jSONArray4;
        JSONArray jSONArray5;
        Iterator it4;
        String str67;
        JSONArray jSONArray6;
        JSONArray jSONArray7;
        Iterator it5;
        JSONArray jSONArray8;
        int size3;
        int i14;
        JSONArray jSONArray9;
        Iterator it6;
        JSONArray jSONArray10;
        Iterator it7;
        JSONArray jSONArray11;
        Iterator it8;
        bg.a aVar3;
        File file26;
        kg.h hVar6;
        k9.e eVarL;
        String strB34;
        String str68;
        q7 q7Var11;
        File file27;
        String str69;
        ag.h hVar7;
        q7 q7Var12;
        hf hfVar;
        String strB35;
        r2 r2Var;
        String str70;
        q7 q7Var13;
        fe feVarJ;
        String strB36;
        r2 r2Var2;
        bg.a aVar4;
        String str71;
        String strB37;
        Integer numX34;
        sh shVarC;
        File file28;
        nb nbVar2 = this;
        we.m mVar4 = nbVar2.O;
        z6 z6Var = (z6) mVar4.f35031a;
        hj.i();
        bg.a aVar5 = bg.a.f2840a;
        int i15 = nbVar2.L;
        kg.h hVar8 = nbVar2.M;
        n6 n6Var6 = nbVar2.P;
        File file29 = nbVar2.N;
        String str72 = "toString(...)";
        switch (i15) {
            case 0:
                n5.y(obj);
                tc tcVar2 = tc.f4936f;
                Long lC3 = cg.f.c(0L);
                Long lC4 = cg.f.c(0L);
                nbVar2.L = 1;
                str = "Required value was null.";
                str2 = "runtimeCompatibilityCertified";
                str3 = "normalInstaller";
                file = file29;
                if (nbVar2.M.a(tcVar2, lC3, lC4, "Reading pack manifest…", nbVar2) != aVar5) {
                    file2 = new File(file, "modrinth.index.json");
                    if (file2.isFile() || file2.length() > 8388608) {
                        throw new sc("INVALID_MANIFEST", "The archive has no valid modrinth.index.json.");
                    }
                    d dVar = d.f3457e;
                    String strA2 = hg.l.A(file2);
                    mb mbVar = new mb(z6Var);
                    a0.j jVar = new a0.j(mVar4, file, (ag.c) null, 11);
                    nbVar2.L = 2;
                    objU = dVar.U(strA2, mbVar, jVar, nbVar2);
                    if (objU != aVar5) {
                        obVar = (ob) objU;
                        vf.g gVarA = obVar.a();
                        q7Var = (q7) gVarA.f34445a;
                        str4 = (String) gVarA.f34446b;
                        str5 = n6Var6.f4404i;
                        if (str5 == null && !kotlin.jvm.internal.m.a(str5, obVar.b())) {
                            throw new sc("INVALID_MANIFEST", "Pack Minecraft version differs from the selected release.");
                        }
                        q7Var2 = n6Var6.j;
                        if ((q7Var2 == null && q7Var2 != q7Var) || ((str6 = n6Var6.f4405k) != null && !kotlin.jvm.internal.m.a(str6, str4))) {
                            throw new sc("INVALID_MANIFEST", "Pack loader differs from the selected release.");
                        }
                        n6Var = n6Var6;
                        n6VarA = n6.a(n6Var, obVar.b(), q7Var, str4, null, 14591);
                        q7Var3 = q7Var;
                        tc tcVar3 = tc.f4931a;
                        Long lC5 = cg.f.c(0L);
                        Long lC6 = cg.f.c(0L);
                        nbVar2.f4421a = obVar;
                        nbVar2.f4422b = q7Var3;
                        nbVar2.f4423c = str4;
                        nbVar2.f4424d = n6VarA;
                        nbVar2.L = 3;
                        objA = nbVar2.M.a(tcVar3, lC5, lC6, "Checking loader compatibility…", nbVar2);
                        nbVar = nbVar2;
                        if (objA != aVar5) {
                            n6Var2 = n6VarA;
                            obVar2 = obVar;
                            str7 = str4;
                            strA = we.m.f(mVar4).f().a(q7Var3, obVar2.b(), str7);
                            if (strA == null) {
                                throw new sc("UNSUPPORTED", strA);
                            }
                            if (wf.m.e0(wf.d0.J(cg.f.b(17), cg.f.b(21), cg.f.b(25)), jg.x(obVar2.b(), q7Var3))) {
                                throw new sc("UNSUPPORTED", "Required Java runtime is not available.");
                            }
                            file3 = new File(file.getParentFile(), "prepared-server");
                            if (!file3.exists()) {
                                throw new IllegalArgumentException("Failed requirement.");
                            }
                            if (file3.mkdirs()) {
                                throw new IllegalStateException("Check failed.");
                            }
                            ag.h context = nbVar.getContext();
                            d dVar2 = d.f3458f;
                            sb sbVarI = d.i(file, obVar2, nbVar.Q, new z3(9, context));
                            Object obj2 = o5.f4487a;
                            q7 q7VarF = o5.f(q7Var3, obVar2.b(), str7);
                            str8 = str7;
                            ag.c cVar = null;
                            lb lbVar = new lb(mVar4, cVar, 0);
                            nb nbVar3 = nbVar;
                            File file30 = file;
                            str9 = "Check failed.";
                            af.k2 k2Var = new af.k2(mVar4, file30, q7VarF, cVar, 18);
                            lb lbVar2 = new lb(mVar4, cVar, 1);
                            nbVar3.f4421a = obVar2;
                            nbVar3.f4422b = q7Var3;
                            nbVar3.f4423c = str8;
                            nbVar3.f4424d = n6Var2;
                            nbVar3.f4425e = file3;
                            nbVar3.f4426f = context;
                            nbVar3.L = 4;
                            mVar = mVar4;
                            n6Var3 = n6Var2;
                            file4 = file30;
                            hVar = context;
                            obVar3 = obVar2;
                            q7Var4 = q7Var3;
                            objP0 = dVar2.p0(sbVarI, obVar3, nbVar3.Q, q7Var4, lbVar, k2Var, lbVar2, nbVar3);
                            nbVar2 = nbVar3;
                            if (objP0 != aVar5) {
                                str10 = str8;
                                file5 = file3;
                                n6Var4 = n6Var3;
                                tbVar = (tb) objP0;
                                wbVar = tbVar.f4926a;
                                listA = tbVar.a();
                                usableSpace = file5.getUsableSpace();
                                arrayList = (ArrayList) listA;
                                size = arrayList.size();
                                jB = 0;
                                i4 = 0;
                                while (i4 < size) {
                                    Object obj3 = arrayList.get(i4);
                                    i4++;
                                    jB = ((jb) obj3).b() + jB;
                                }
                                if (usableSpace < jB + 536870912) {
                                    throw new sc("INSUFFICIENT_STORAGE", "Not enough space for server files and loader reserve.");
                                }
                                File file31 = file5;
                                q7Var5 = q7Var4;
                                file6 = file31;
                                tbVar2 = tbVar;
                                wbVar2 = wbVar;
                                list = listA;
                                file7 = file4;
                                str11 = str2;
                                hVar2 = hVar;
                                hVar3 = hVar8;
                                i10 = 0;
                                obVar4 = obVar3;
                                it = arrayList.iterator();
                                str12 = str3;
                                i11 = 0;
                                str13 = str10;
                                mVar2 = mVar;
                                while (it.hasNext()) {
                                    next = it.next();
                                    aVar = aVar5;
                                    i12 = i11 + 1;
                                    if (i11 < 0) {
                                        th.N();
                                        throw null;
                                    }
                                    jb jbVar = (jb) next;
                                    ug.e0.o(nbVar2.getContext());
                                    File fileT = sj.t(file6, jbVar.c());
                                    z6 z6Var2 = (z6) mVar2.f35031a;
                                    kb kbVar = new kb(hVar3, i11, list, null);
                                    nbVar2.f4421a = obVar4;
                                    nbVar2.f4422b = q7Var5;
                                    nbVar2.f4423c = str13;
                                    nbVar2.f4424d = n6Var4;
                                    nbVar2.f4425e = file6;
                                    nbVar2.f4426f = hVar2;
                                    nbVar2.C = tbVar2;
                                    nbVar2.D = wbVar2;
                                    nbVar2.E = list;
                                    nbVar2.F = mVar2;
                                    nbVar2.G = hVar3;
                                    nbVar2.H = it;
                                    i10 = i10;
                                    nbVar2.I = i10;
                                    i11 = i12;
                                    nbVar2.J = i11;
                                    list2 = list;
                                    nbVar2.L = 5;
                                    mVar3 = mVar2;
                                    it2 = it;
                                    objE = z6Var2.e(jbVar, fileT, kbVar, nbVar2);
                                    aVar5 = aVar;
                                    if (objE == aVar5) {
                                        mVar2 = mVar3;
                                        list = list2;
                                        it = it2;
                                    }
                                }
                                tcVar = tc.D;
                                lC = cg.f.c(0L);
                                lC2 = cg.f.c(0L);
                                nbVar2.f4421a = obVar4;
                                nbVar2.f4422b = q7Var5;
                                nbVar2.f4423c = str13;
                                nbVar2.f4424d = n6Var4;
                                nbVar2.f4425e = file6;
                                nbVar2.f4426f = hVar2;
                                nbVar2.C = tbVar2;
                                nbVar2.D = wbVar2;
                                nbVar2.E = null;
                                nbVar2.F = null;
                                nbVar2.G = null;
                                nbVar2.H = null;
                                nbVar2.L = 6;
                                hVar4 = hVar2;
                                file8 = file6;
                                if (nbVar2.M.a(tcVar, lC, lC2, "Applying server configuration…", nbVar2) == aVar5) {
                                    q7Var6 = q7Var5;
                                    str14 = str13;
                                    tbVar3 = tbVar2;
                                    file9 = file7;
                                    sj.n(file9, file8, tbVar3.c(), new z3(10, hVar4));
                                    strB = obVar4.b();
                                    numX = jg.x(obVar4.b(), q7Var6);
                                    if (numX != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    q7Var7 = q7Var6;
                                    listA2 = ig.f3992a.a(file8, strB, q7Var7, str14, numX.intValue());
                                    zIsEmpty = listA2.isEmpty();
                                    str15 = "otherEntryPayloadsUnchanged";
                                    str16 = "changedAnnotations";
                                    str17 = "bytecodeChanged";
                                    str18 = "resultSha256";
                                    str19 = "originalSha256";
                                    str20 = "originalBackup";
                                    wb wbVar3 = wbVar2;
                                    str21 = "recipe";
                                    if (zIsEmpty) {
                                        str22 = str12;
                                        str23 = str11;
                                        str24 = str72;
                                    } else {
                                        wf wfVar = (wf) wf.m.E0(listA2);
                                        File file32 = new File(file8, "mchost-datapack-validator-compatibility.json");
                                        str22 = str12;
                                        str23 = str11;
                                        String string = new JSONObject().put(str22, true).put(str23, false).put("symlinkValidationPreserved", true).put("recipe", wfVar.f()).put("originalSha256", wfVar.d()).put("resultSha256", wfVar.g()).put("originalBackup", wfVar.c()).put("bytecodeChanged", true).put("changedAnnotations", 0).put("otherEntryPayloadsUnchanged", wfVar.e()).put("ownBridgeSha256", "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f").toString();
                                        str24 = str72;
                                        kotlin.jvm.internal.m.e(string, str24);
                                        hg.l.H(file32, string);
                                    }
                                    strB2 = obVar4.b();
                                    numX2 = jg.x(obVar4.b(), q7Var7);
                                    if (numX2 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    listA3 = xh.f5301a.a(file8, strB2, q7Var7, str14, numX2.intValue());
                                    file10 = file8;
                                    str25 = str14;
                                    if (listA3.isEmpty()) {
                                        file11 = file10;
                                        str26 = str22;
                                    } else {
                                        File file33 = new File(file10, "mchost-waila-client-plugin-compatibility.json");
                                        JSONObject jSONObjectPut = new JSONObject().put(str22, true).put(str23, false).put("serverGameplayClassesPreserved", true);
                                        jSONArray11 = new JSONArray();
                                        it8 = listA3.iterator();
                                        while (it8.hasNext()) {
                                            Iterator it9 = it8;
                                            wf wfVar2 = (wf) it8.next();
                                            jSONArray11.put(new JSONObject().put("recipe", wfVar2.f()).put("originalSha256", wfVar2.d()).put("resultSha256", wfVar2.g()).put("originalBackup", wfVar2.c()).put("bytecodeChanged", wfVar2.f5212h).put("otherEntryPayloadsUnchanged", wfVar2.e()));
                                            str22 = str22;
                                            it8 = it9;
                                            file10 = file10;
                                        }
                                        file11 = file10;
                                        str26 = str22;
                                        String string2 = jSONObjectPut.put("repairs", jSONArray11).toString();
                                        kotlin.jvm.internal.m.e(string2, str24);
                                        hg.l.H(file33, string2);
                                    }
                                    Object obj4 = bh.f3315a;
                                    strB3 = obVar4.b();
                                    numX3 = jg.x(obVar4.b(), q7Var7);
                                    if (numX3 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    file12 = file11;
                                    listA4 = bh.a(file12, strB3, q7Var7, str25, numX3.intValue());
                                    if (listA4.isEmpty()) {
                                        file13 = file12;
                                        str27 = str26;
                                        str28 = str16;
                                        str29 = str23;
                                        str30 = "bytecodeChanged";
                                    } else {
                                        File file34 = new File(file12, "mchost-mainhttp-bootstrap-compatibility.json");
                                        str27 = str26;
                                        str29 = str23;
                                        JSONObject jSONObjectPut2 = new JSONObject().put(str27, true).put(str29, false).put("realProvidersAndActivationCallbacksPreserved", true);
                                        jSONArray10 = new JSONArray();
                                        it7 = listA4.iterator();
                                        while (it7.hasNext()) {
                                            wf wfVar3 = (wf) it7.next();
                                            File file35 = file12;
                                            String str73 = str16;
                                            jSONArray10.put(new JSONObject().put("recipe", wfVar3.f()).put("originalSha256", wfVar3.d()).put("resultSha256", wfVar3.g()).put("originalBackup", wfVar3.c()).put(str17, true).put(str73, 0).put("otherEntryPayloadsUnchanged", wfVar3.e()));
                                            it7 = it7;
                                            str17 = str17;
                                            str16 = str73;
                                            file12 = file35;
                                        }
                                        file13 = file12;
                                        str28 = str16;
                                        str30 = str17;
                                        String string3 = jSONObjectPut2.put("repairs", jSONArray10).toString();
                                        kotlin.jvm.internal.m.e(string3, str24);
                                        hg.l.H(file34, string3);
                                    }
                                    strB4 = obVar4.b();
                                    numX4 = jg.x(obVar4.b(), q7Var7);
                                    if (numX4 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    listA5 = hg.f3908a.a(file13, strB4, q7Var7, str25, numX4.intValue());
                                    file14 = file13;
                                    str31 = "allAuthorClassesUnchanged";
                                    if (listA5.isEmpty()) {
                                        str32 = "allAuthorClassesUnchanged";
                                        str33 = str27;
                                        str34 = str29;
                                    } else {
                                        File file36 = new File(file14, "mchost-client-render-mixin-role.json");
                                        JSONObject jSONObjectPut3 = new JSONObject().put(str27, true).put(str29, false).put("allAuthorClassesUnchanged", true).put("serverCommonMixinsPreserved", true);
                                        jSONArray9 = new JSONArray();
                                        it6 = listA5.iterator();
                                        while (it6.hasNext()) {
                                            Iterator it10 = it6;
                                            wf wfVar4 = (wf) it6.next();
                                            jSONArray9.put(new JSONObject().put("recipe", wfVar4.f()).put("originalSha256", wfVar4.d()).put("resultSha256", wfVar4.g()).put("originalBackup", wfVar4.c()).put(str30, wfVar4.f5212h).put(str28, wfVar4.f5211g).put("otherEntryPayloadsUnchanged", wfVar4.e()));
                                            str27 = str27;
                                            it6 = it10;
                                            str29 = str29;
                                            str31 = str31;
                                        }
                                        str32 = str31;
                                        str33 = str27;
                                        str34 = str29;
                                        String string4 = jSONObjectPut3.put("repairs", jSONArray9).toString();
                                        kotlin.jvm.internal.m.e(string4, str24);
                                        hg.l.H(file36, string4);
                                    }
                                    hhVar = hh.f3909a;
                                    strB5 = obVar4.b();
                                    numX5 = jg.x(obVar4.b(), q7Var7);
                                    if (numX5 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    listA6 = hhVar.a(file14, strB5, q7Var7, str25, numX5.intValue());
                                    kgVar = kg.f4166a;
                                    strB6 = obVar4.b();
                                    numX6 = jg.x(obVar4.b(), q7Var7);
                                    if (numX6 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    arrayListA0 = wf.m.A0(kgVar.a(file14, strB6, q7Var7, str25, numX6.intValue()), listA6);
                                    if (arrayListA0.isEmpty()) {
                                        str35 = str33;
                                        str36 = str34;
                                    } else {
                                        jSONArray8 = new JSONArray();
                                        size3 = arrayListA0.size();
                                        for (i14 = 0; i14 < size3; i14++) {
                                            gh ghVar = (gh) arrayListA0.get(i14);
                                            jSONArray8.put(new JSONObject().put("recipe", ghVar.e()).put("originalSha256", ghVar.c()).put("resultSha256", ghVar.f()).put("originalBackup", ghVar.b()).put("changedEntries", new JSONArray((Collection) ghVar.a())).put("otherEntryPayloadsUnchanged", ghVar.d()).put("changedClasses", 0).put(str28, 0).put(str30, false).put(str32, true).put("allBiomeTagsUnchanged", true).put("allNestedProvidersUnchanged", true));
                                            arrayListA0 = arrayListA0;
                                            size3 = size3;
                                        }
                                        File file37 = new File(file14, "mchost-passive-forge-data-compatibility.json");
                                        str35 = str33;
                                        str36 = str34;
                                        String string5 = new JSONObject().put(str35, true).put(str36, false).put("repairs", jSONArray8).toString();
                                        kotlin.jvm.internal.m.e(string5, str24);
                                        hg.l.H(file37, string5);
                                    }
                                    strB7 = obVar4.b();
                                    numX7 = jg.x(obVar4.b(), q7Var7);
                                    if (numX7 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    listA7 = fh.f3717a.a(r7, strB7, q7Var7, str25, numX7.intValue());
                                    q7Var8 = q7Var7;
                                    str37 = str25;
                                    if (listA7.isEmpty()) {
                                        str38 = str35;
                                        str39 = str37;
                                    } else {
                                        File file38 = new File(file14, "mchost-neoforge-client-entrypoint-compatibility.json");
                                        JSONObject jSONObjectPut4 = new JSONObject().put(str35, true).put(str36, false).put("serverDataAndCodePreserved", true);
                                        jSONArray7 = new JSONArray();
                                        it5 = listA7.iterator();
                                        while (it5.hasNext()) {
                                            Iterator it11 = it5;
                                            wf wfVar5 = (wf) it5.next();
                                            jSONArray7.put(new JSONObject().put("recipe", wfVar5.f()).put("originalSha256", wfVar5.d()).put("resultSha256", wfVar5.g()).put("originalBackup", wfVar5.c()).put(str30, wfVar5.f5212h).put(str28, wfVar5.f5211g).put("otherEntryPayloadsUnchanged", wfVar5.e()));
                                            str35 = str35;
                                            it5 = it11;
                                            str37 = str37;
                                        }
                                        str38 = str35;
                                        str39 = str37;
                                        String string6 = jSONObjectPut4.put("repairs", jSONArray7).toString();
                                        kotlin.jvm.internal.m.e(string6, str24);
                                        hg.l.H(file38, string6);
                                    }
                                    strB8 = obVar4.b();
                                    numX8 = jg.x(obVar4.b(), q7Var8);
                                    if (numX8 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    file15 = file14;
                                    str40 = str39;
                                    listD = e1.d(file15, strB8, q7Var8, str40, numX8.intValue());
                                    if (listD.isEmpty()) {
                                        file16 = file15;
                                        str41 = str40;
                                        str42 = str38;
                                    } else {
                                        File file39 = new File(file15, "mchost-client-event-subscriber-compatibility.json");
                                        String str74 = str38;
                                        str42 = str74;
                                        str67 = str36;
                                        JSONObject jSONObjectPut5 = new JSONObject().put(str74, true).put(str67, false);
                                        jSONArray6 = new JSONArray();
                                        for (wf wfVar6 : listD) {
                                            String str75 = str67;
                                            jSONArray6.put(new JSONObject().put("recipe", wfVar6.f()).put("originalSha256", wfVar6.d()).put("resultSha256", wfVar6.g()).put("originalBackup", wfVar6.c()).put(str30, wfVar6.f5212h).put(str28, wfVar6.f5211g).put("otherEntryPayloadsUnchanged", wfVar6.e()));
                                            file15 = file15;
                                            str40 = str40;
                                            str67 = str75;
                                        }
                                        str36 = str67;
                                        file16 = file15;
                                        str41 = str40;
                                        String string7 = jSONObjectPut5.put("repairs", jSONArray6).toString();
                                        kotlin.jvm.internal.m.e(string7, str24);
                                        hg.l.H(file39, string7);
                                    }
                                    strB9 = obVar4.b();
                                    numX9 = jg.x(obVar4.b(), q7Var8);
                                    if (numX9 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    file17 = file16;
                                    str43 = str41;
                                    listB = nh.b(file17, strB9, q7Var8, str43, numX9.intValue());
                                    if (listB.isEmpty()) {
                                        file18 = file17;
                                        str44 = str43;
                                    } else {
                                        File file40 = new File(file17, "mchost-scoreboard-lifecycle-compatibility.json");
                                        JSONObject jSONObjectPut6 = new JSONObject().put(str42, true).put(str36, false).put("ownBridgeSha256", "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a");
                                        jSONArray5 = new JSONArray();
                                        it4 = listB.iterator();
                                        while (it4.hasNext()) {
                                            Iterator it12 = it4;
                                            wf wfVar7 = (wf) it4.next();
                                            jSONArray5.put(new JSONObject().put("recipe", wfVar7.f()).put("originalSha256", wfVar7.d()).put("resultSha256", wfVar7.g()).put("originalBackup", wfVar7.c()).put(str30, wfVar7.f5212h).put(str28, wfVar7.f5211g).put("otherEntryPayloadsUnchanged", wfVar7.e()));
                                            file17 = file17;
                                            it4 = it12;
                                            str43 = str43;
                                        }
                                        file18 = file17;
                                        str44 = str43;
                                        String string8 = jSONObjectPut6.put("repairs", jSONArray5).toString();
                                        kotlin.jvm.internal.m.e(string8, str24);
                                        hg.l.H(file40, string8);
                                    }
                                    strB10 = obVar4.b();
                                    numX10 = jg.x(obVar4.b(), q7Var8);
                                    if (numX10 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    file19 = file18;
                                    str45 = str44;
                                    listB2 = g1.b(file19, strB10, q7Var8, str45, numX10.intValue());
                                    if (listB2.isEmpty()) {
                                        str46 = "resultSha256";
                                        str47 = "originalBackup";
                                        q7Var9 = q7Var8;
                                        str48 = str45;
                                        str49 = str42;
                                        str50 = str36;
                                    } else {
                                        jSONArray3 = new JSONArray();
                                        for (wf wfVar8 : listB2) {
                                            String str76 = str45;
                                            q7 q7Var14 = q7Var8;
                                            JSONObject jSONObjectPut7 = new JSONObject().put("recipe", wfVar8.f()).put("originalSha256", wfVar8.d()).put(str18, wfVar8.g()).put(str20, wfVar8.c());
                                            jSONArray4 = new JSONArray();
                                            for (vf vfVar : wfVar8.b()) {
                                                jSONArray4.put(new JSONObject().put("classPath", vfVar.a()).put("originalClassSha256", vfVar.b()).put("patchClassSha256", vfVar.c()));
                                                str20 = str20;
                                                str18 = str18;
                                            }
                                            jSONArray3.put(jSONObjectPut7.put("classPatches", jSONArray4).put("otherEntryPayloadsUnchanged", wfVar8.e()).put("changedMethodAnnotations", 1).put(str30, false).put("serverFireLogicRetained", true).put("wholeMixinMovedOrRemoved", false));
                                            q7Var8 = q7Var14;
                                            str45 = str76;
                                            str20 = str20;
                                            str18 = str18;
                                        }
                                        str46 = str18;
                                        str47 = str20;
                                        q7Var9 = q7Var8;
                                        str48 = str45;
                                        File file41 = new File(file19, "mchost-client-method-role-compatibility.json");
                                        str49 = str42;
                                        str50 = str36;
                                        String string9 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray3).toString();
                                        kotlin.jvm.internal.m.e(string9, str24);
                                        hg.l.H(file41, string9);
                                    }
                                    List list3 = gg.f3814a;
                                    strB11 = obVar4.b();
                                    q7Var10 = q7Var9;
                                    numX11 = jg.x(obVar4.b(), q7Var10);
                                    if (numX11 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    str51 = str48;
                                    listA8 = gg.a(file19, strB11, q7Var10, str51, numX11.intValue());
                                    if (listA8.isEmpty()) {
                                        str52 = "originalSha256";
                                        str53 = "recipe";
                                        str54 = str51;
                                    } else {
                                        jSONArray = new JSONArray();
                                        it3 = listA8.iterator();
                                        while (it3.hasNext()) {
                                            eg egVar = (eg) it3.next();
                                            Iterator it13 = it3;
                                            String str77 = str51;
                                            String str78 = str19;
                                            JSONObject jSONObjectPut8 = new JSONObject().put(str21, egVar.j()).put(str19, egVar.g()).put(str46, egVar.k()).put(str47, egVar.e()).put("classPath", egVar.d()).put("originalClassSha256", egVar.f()).put("patchClassSha256", egVar.i()).put(str15, egVar.h());
                                            jSONArray2 = new JSONArray();
                                            String str79 = str15;
                                            arrayList2 = (ArrayList) egVar.c();
                                            size2 = arrayList2.size();
                                            String str80 = str21;
                                            i13 = 0;
                                            while (i13 < size2) {
                                                Object obj5 = arrayList2.get(i13);
                                                i13++;
                                                cg cgVar = (cg) obj5;
                                                jSONArray2.put(new JSONObject().put("classPath", cgVar.a()).put("originalClassSha256", cgVar.b()).put("patchClassSha256", cgVar.c()));
                                                size2 = size2;
                                                arrayList2 = arrayList2;
                                            }
                                            jSONArray.put(jSONObjectPut8.put("classPatches", jSONArray2).put(str28, egVar.b()).put(str30, egVar.a()));
                                            it3 = it13;
                                            str19 = str78;
                                            str51 = str77;
                                            str21 = str80;
                                            str15 = str79;
                                        }
                                        str52 = str19;
                                        str53 = str21;
                                        str54 = str51;
                                        File file42 = new File(file19, "mchost-common-config-field-compatibility.json");
                                        String string10 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray).toString();
                                        kotlin.jvm.internal.m.e(string10, str24);
                                        hg.l.H(file42, string10);
                                    }
                                    strB12 = obVar4.b();
                                    numX12 = jg.x(obVar4.b(), q7Var10);
                                    if (numX12 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    str55 = str54;
                                    rjVarD = sj.d(file19, strB12, q7Var10, str55, numX12.intValue());
                                    if (rjVarD != null) {
                                        File file43 = new File(file19, "mchost-stacc-compatibility.json");
                                        str57 = str52;
                                        str58 = str53;
                                        JSONObject jSONObjectPut9 = s.f0.t(str58, "reviewed-stacc-153-original-field-annotation", str57, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f").put(str46, "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649");
                                        String strA3 = rjVarD.a();
                                        str59 = str47;
                                        str56 = "changedClasses";
                                        String strK = a4.a.k(jSONObjectPut9.put(str59, strA3).put("originalJarCount", rjVarD.b()).put("otherOriginalJarsUnchanged", true).put(str56, 1).put(str28, 1).put(str30, false), str49, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK, str24);
                                        hg.l.H(file43, strK);
                                    } else {
                                        str56 = r12;
                                        str57 = str52;
                                        str58 = str53;
                                        str59 = str47;
                                    }
                                    strB13 = obVar4.b();
                                    numX13 = jg.x(obVar4.b(), q7Var10);
                                    if (numX13 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    uVarE = v.e(file19, strB13, q7Var10, str55, numX13.intValue());
                                    if (uVarE != null) {
                                        File file44 = new File(file19, "mchost-besmirchment-compatibility.json");
                                        str61 = str46;
                                        str60 = "otherOriginalJarsUnchanged";
                                        String string11 = s.f0.t(str58, "author-besmirchment-1201-2-common-annotations", str57, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83").put(str61, "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3").put(str59, uVarE.a()).put("originalJarCount", uVarE.b()).put(str60, true).put(str56, 13).put(str28, 14).put(str30, false).put(str49, true).put("authorCommit", "0160a86e8981736daaa8647ea501d2404d41fadf").put(str50, false).toString();
                                        kotlin.jvm.internal.m.e(string11, str24);
                                        hg.l.H(file44, string11);
                                    } else {
                                        str60 = r1;
                                        str61 = str46;
                                    }
                                    LinkedHashMap linkedHashMap = wh.f5216a;
                                    strB14 = obVar4.b();
                                    numX14 = jg.x(obVar4.b(), q7Var10);
                                    if (numX14 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    vhVarA = wh.a(file19, strB14, q7Var10, str55, numX14.intValue());
                                    if (vhVarA != null) {
                                        File file45 = new File(file19, "mchost-truncated-directory-recovery.json");
                                        JSONObject jSONObjectPut10 = new JSONObject().put(str58, vhVarA.c()).put(str57, vhVarA.b()).put(str61, vhVarA.d()).put(str59, vhVarA.a()).put("allEntryPayloadsUnchanged", true).put(str30, false).put(str60, true);
                                        str62 = str49;
                                        String strK2 = a4.a.k(jSONObjectPut10, str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK2, str24);
                                        hg.l.H(file45, strK2);
                                    } else {
                                        str62 = str49;
                                    }
                                    List list4 = o3.f4484a;
                                    strB15 = obVar4.b();
                                    numX15 = jg.x(obVar4.b(), q7Var10);
                                    if (numX15 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    m3VarA = o3.a(file19, strB15, q7Var10, str55, numX15.intValue());
                                    if (m3VarA != null) {
                                        File file46 = new File(file9.getParentFile(), "dedicated-server-compatibility.json");
                                        str63 = "originalJarCount";
                                        String strK3 = a4.a.k(new JSONObject().put(str58, m3VarA.d()).put("originalModSha512", m3VarA.c()).put("bridgeSha256", m3VarA.a()).put(str63, m3VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK3, str24);
                                        hg.l.H(file46, strK3);
                                    } else {
                                        str63 = r2;
                                    }
                                    strB16 = obVar4.b();
                                    numX16 = jg.x(obVar4.b(), q7Var10);
                                    if (numX16 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    b1VarB = c1.b(file19, strB16, q7Var10, str55, numX16.intValue());
                                    if (b1VarB != null) {
                                        File file47 = new File(file9.getParentFile(), "completeconfig-server-field-compatibility.json");
                                        String strK4 = a4.a.k(s.f0.t(str58, "reviewed-completeconfig-250-server-checkbox-field", "bridgeSha256", "48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8").put(str63, b1VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK4, str24);
                                        hg.l.H(file47, strK4);
                                    }
                                    strB17 = obVar4.b();
                                    numX17 = jg.x(obVar4.b(), q7Var10);
                                    if (numX17 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    hiVarC = ii.c(file19, strB17, q7Var10, str55, numX17.intValue());
                                    if (hiVarC != null) {
                                        File file48 = new File(file9.getParentFile(), "reviewed-ryo-023-unreachable-client-signatures.json");
                                        String strK5 = a4.a.k(s.f0.t(str58, "reviewed-ryo-023-unreachable-client-signatures", "bridgeSha256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f").put(str63, hiVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK5, str24);
                                        hg.l.H(file48, strK5);
                                    }
                                    strB18 = obVar4.b();
                                    numX18 = jg.x(obVar4.b(), q7Var10);
                                    if (numX18 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    k3VarH = l3.h(file19, strB18, q7Var10, str55, numX18.intValue());
                                    if (k3VarH != null) {
                                        File file49 = new File(file9.getParentFile(), "reviewed-dh-221-forge-server-listeners.json");
                                        String strK6 = a4.a.k(s.f0.t(str58, "reviewed-dh-221-forge-server-listeners", "bridgeSha256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd").put(str63, k3VarH.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK6, str24);
                                        hg.l.H(file49, strK6);
                                    }
                                    strB19 = obVar4.b();
                                    numX19 = jg.x(obVar4.b(), q7Var10);
                                    if (numX19 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    i3VarC = j3.c(file19, strB19, q7Var10, str55, numX19.intValue());
                                    if (i3VarC != null) {
                                        file25 = new File(file19, "mchost-dh210-compatibility.json");
                                        if (file25.createNewFile()) {
                                            throw new IllegalStateException(str9);
                                        }
                                        String strK7 = a4.a.k(s.f0.t(str58, "reviewed-dh-210-forge-server-listeners", "bridgeSha256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a").put(str63, i3VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK7, str24);
                                        hg.l.H(file25, strK7);
                                    }
                                    str64 = str9;
                                    strB20 = obVar4.b();
                                    numX20 = jg.x(obVar4.b(), q7Var10);
                                    if (numX20 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    e0VarE = f0.e(file19, strB20, q7Var10, str55, numX20.intValue());
                                    if (e0VarE != null) {
                                        File file50 = new File(file9.getParentFile(), "cbc-server-visual-compatibility.json");
                                        String strK8 = a4.a.k(s.f0.t(str58, "reviewed-cbc-510-server-visual-linkage", "bridgeSha256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab").put(str63, e0VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK8, str24);
                                        hg.l.H(file50, strK8);
                                    }
                                    strB21 = obVar4.b();
                                    numX21 = jg.x(obVar4.b(), q7Var10);
                                    if (numX21 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    m5VarC = n5.c(file19, strB21, q7Var10, str55, numX21.intValue());
                                    if (m5VarC != null) {
                                        File file51 = new File(file9.getParentFile(), "lan-client-methods-compatibility.json");
                                        String strK9 = a4.a.k(s.f0.t(str58, "reviewed-lan-176-client-method-linkage", "bridgeSha256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa").put(str63, m5VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK9, str24);
                                        hg.l.H(file51, strK9);
                                    }
                                    strB22 = obVar4.b();
                                    numX22 = jg.x(obVar4.b(), q7Var10);
                                    if (numX22 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    z4VarG = a5.g(file19, strB22, q7Var10, str55, numX22.intValue());
                                    if (z4VarG != null) {
                                        File file52 = new File(file9.getParentFile(), "forge-lan-client-methods-compatibility.json");
                                        String strK10 = a4.a.k(s.f0.t(str58, "reviewed-forge-lan-176-client-method-linkage", "bridgeSha256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f").put(str63, z4VarG.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK10, str24);
                                        hg.l.H(file52, strK10);
                                    }
                                    strB23 = obVar4.b();
                                    numX23 = jg.x(obVar4.b(), q7Var10);
                                    if (numX23 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    mjVarB = nj.b(file19, strB23, q7Var10, str55, numX23.intValue());
                                    if (mjVarB != null) {
                                        File file53 = new File(file9.getParentFile(), "skeletal-server-render-compatibility.json");
                                        String strK11 = a4.a.k(s.f0.t(str58, "reviewed-skeletal-133-server-render-role", "bridgeSha256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe").put(str63, mjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK11, str24);
                                        hg.l.H(file53, strK11);
                                    }
                                    strB24 = obVar4.b();
                                    numX24 = jg.x(obVar4.b(), q7Var10);
                                    if (numX24 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    w5VarA = x5.a(file19, strB24, q7Var10, str55, numX24.intValue());
                                    if (w5VarA != null) {
                                        file24 = new File(file19, "mchost-minemenu-keys-compatibility.json");
                                        if (file24.createNewFile()) {
                                            throw new IllegalStateException(str64);
                                        }
                                        String strK12 = a4.a.k(s.f0.t(str58, "reviewed-minemenu-1123-client-key-reflection", "bridgeSha256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d").put(str63, w5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK12, str24);
                                        hg.l.H(file24, strK12);
                                    }
                                    strB25 = obVar4.b();
                                    numX25 = jg.x(obVar4.b(), q7Var10);
                                    if (numX25 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    ocVarC = pc.c(file19, strB25, q7Var10, str55, numX25.intValue());
                                    if (ocVarC != null) {
                                        file23 = new File(file19, "mchost-original-armor-contract.json");
                                        if (file23.createNewFile()) {
                                            throw new IllegalStateException(str64);
                                        }
                                        String strK13 = a4.a.k(s.f0.t(str58, "reviewed-original-armor-name-contract", "bridgeSha256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb").put(str63, ocVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK13, str24);
                                        hg.l.H(file23, strK13);
                                    }
                                    strB26 = obVar4.b();
                                    numX26 = jg.x(obVar4.b(), q7Var10);
                                    if (numX26 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    qcVarE = rc.e(file19, strB26, q7Var10, str55, numX26.intValue());
                                    if (qcVarE != null) {
                                        file22 = new File(file19, "mchost-original-service-discovery.json");
                                        if (file22.createNewFile()) {
                                            throw new IllegalStateException(str64);
                                        }
                                        String strK14 = a4.a.k(s.f0.t(str58, "reviewed-original-service-loader-choice", "bridgeSha256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da").put(str63, qcVarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK14, str24);
                                        hg.l.H(file22, strK14);
                                    }
                                    strB27 = obVar4.b();
                                    numX27 = jg.x(obVar4.b(), q7Var10);
                                    if (numX27 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    f1VarA = g1.a(file19, strB27, q7Var10, str55, numX27.intValue());
                                    if (f1VarA != null) {
                                        file21 = new File(file19, "mchost-core38-watcher-lifecycle.json");
                                        if (file21.createNewFile()) {
                                            throw new IllegalStateException(str64);
                                        }
                                        String strK15 = a4.a.k(s.f0.t(str58, "reviewed-core38-watcher-121-shutdown", "bridgeSha256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c").put(str63, f1VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK15, str24);
                                        hg.l.H(file21, strK15);
                                    }
                                    strB28 = obVar4.b();
                                    numX28 = jg.x(obVar4.b(), q7Var10);
                                    if (numX28 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    d1VarC = e1.c(file19, strB28, q7Var10, str55, numX28.intValue());
                                    if (d1VarC != null) {
                                        File file54 = new File(file9.getParentFile(), "skeleton-server-config-directory-compatibility.json");
                                        String strK16 = a4.a.k(s.f0.t(str58, "reviewed-skeleton-101-server-config-directory", "bridgeSha256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a").put(str63, d1VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK16, str24);
                                        hg.l.H(file54, strK16);
                                    }
                                    strB29 = obVar4.b();
                                    numX29 = jg.x(obVar4.b(), q7Var10);
                                    if (numX29 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    s5VarB = t5.b(file19, strB29, q7Var10, str55, numX29.intValue());
                                    if (s5VarB != null) {
                                        File file55 = new File(file9.getParentFile(), "mana-optional-integration-compatibility.json");
                                        String strK17 = a4.a.k(s.f0.t(str58, "reviewed-mana-103-optional-provider-presence", "bridgeSha256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3").put(str63, s5VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK17, str24);
                                        hg.l.H(file55, strK17);
                                    }
                                    strB30 = obVar4.b();
                                    numX30 = jg.x(obVar4.b(), q7Var10);
                                    if (numX30 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    i5VarE = j5.e(file19, strB30, q7Var10, str55, numX30.intValue());
                                    if (i5VarE != null) {
                                        File file56 = new File(file9.getParentFile(), "jamlib-server-menu-compatibility.json");
                                        String strK18 = a4.a.k(s.f0.t(str58, "reviewed-jamlib-107-server-menu-linkage", "bridgeSha256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594").put(str63, i5VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK18, str24);
                                        hg.l.H(file56, strK18);
                                    }
                                    strB31 = obVar4.b();
                                    numX31 = jg.x(obVar4.b(), q7Var10);
                                    if (numX31 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    gjVarB = hj.b(file19, strB31, q7Var10, str55, numX31.intValue());
                                    if (gjVarB != null) {
                                        File file57 = new File(file9.getParentFile(), "server-player-selector-compatibility.json");
                                        String strK19 = a4.a.k(s.f0.t(str58, "reviewed-server-player-selector153", "bridgeSha256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784").put(str63, gjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK19, str24);
                                        hg.l.H(file57, strK19);
                                    }
                                    Object obj6 = mc.f4330a;
                                    strB32 = obVar4.b();
                                    numX32 = jg.x(obVar4.b(), q7Var10);
                                    if (numX32 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    lcVarA = mc.a(file19, strB32, q7Var10, str55, numX32.intValue());
                                    if (lcVarA != null) {
                                        File file58 = new File(file9.getParentFile(), "optional-datapack-condition-compatibility.json");
                                        str65 = str59;
                                        String string12 = s.f0.t(str58, "reviewed-optional-apotheosis-module-conditions", str57, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32").put(str61, lcVarA.c()).put("changedResources", lcVarA.a()).put("otherEntriesUnchanged", true).put(str65, lcVarA.b()).put(str62, true).put(str50, false).toString();
                                        kotlin.jvm.internal.m.e(string12, str24);
                                        hg.l.H(file58, string12);
                                    } else {
                                        str65 = str59;
                                    }
                                    Set set = n0.f4367a;
                                    strB33 = obVar4.b();
                                    numX33 = jg.x(obVar4.b(), q7Var10);
                                    if (numX33 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    m0VarA = n0.a(file19, strB33, q7Var10, str55, numX33.intValue());
                                    if (m0VarA != null) {
                                        File file59 = new File(file9.getParentFile(), "chunk-request-compatibility.json");
                                        String strK20 = a4.a.k(new JSONObject().put(str58, m0VarA.c()).put("bridgeSha256", m0VarA.a()).put(str63, m0VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK20, str24);
                                        hg.l.H(file59, strK20);
                                    }
                                    file20 = new File(file19, "mchost-lifecycle-compatibility.json");
                                    if (!file20.exists() || Files.isSymbolicLink(file20.toPath())) {
                                        throw new IllegalArgumentException("Reserved lifecycle metadata path already belongs to the archive");
                                    }
                                    List list5 = ah.f3245a;
                                    String strB38 = obVar4.b();
                                    Integer numX35 = jg.x(obVar4.b(), q7Var10);
                                    if (numX35 == null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    yg ygVarA = ah.a(file19, strB38, q7Var10, str55, numX35.intValue());
                                    if (ygVarA != null) {
                                        if (!file20.createNewFile()) {
                                            throw new IllegalStateException(str64);
                                        }
                                        String strK21 = a4.a.k(new JSONObject().put(str58, ygVarA.c()).put("bridgeSha256", ygVarA.a()).put(str63, ygVarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK21, str24);
                                        hg.l.H(file20, strK21);
                                    }
                                    Set set2 = z5.f5413a;
                                    String strB39 = obVar4.b();
                                    Integer numX36 = jg.x(obVar4.b(), q7Var10);
                                    if (numX36 == null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    y5 y5VarA = z5.a(file19, strB39, q7Var10, str55, numX36.intValue());
                                    if (y5VarA != null) {
                                        File file60 = new File(file9.getParentFile(), "mixed-tick-compatibility.json");
                                        String strK22 = a4.a.k(s.f0.t(str58, "reviewed-mixed-tick-1201", "bridgeSha256", "e2585697c0b7aef0bdbaca04c2ce31ae04677c8d2617bd999bdcd14f2b4d4376").put(str63, y5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK22, str24);
                                        hg.l.H(file60, strK22);
                                    }
                                    Set set3 = y.f5312a;
                                    String strB40 = obVar4.b();
                                    Integer numX37 = jg.x(obVar4.b(), q7Var10);
                                    if (numX37 == null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    x xVarA = y.a(file19, strB40, q7Var10, str55, numX37.intValue());
                                    if (xVarA != null) {
                                        File file61 = new File(file9.getParentFile(), "calc-server-role-compatibility.json");
                                        String strK23 = a4.a.k(s.f0.t(str58, "reviewed-calc-server-role-261", "bridgeSha256", "9e6308d48a359a8b09a784ea17205e95d8315c595f6b73f7cb72ac4b8f97446d").put(str63, xVarA.a()).put("originalJarsUnchanged", true).put(str62, true), str50, false, "playerWorkloadsVerified", false);
                                        kotlin.jvm.internal.m.e(strK23, str24);
                                        hg.l.H(file61, strK23);
                                    }
                                    Set set4 = wc.f5197a;
                                    String strB41 = obVar4.b();
                                    Integer numX38 = jg.x(obVar4.b(), q7Var10);
                                    if (numX38 == null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    vc vcVarA = wc.a(file19, strB41, q7Var10, str55, numX38.intValue());
                                    if (vcVarA != null) {
                                        File file62 = new File(file9.getParentFile(), "pack-scheduler-compatibility.json");
                                        String strK24 = a4.a.k(s.f0.t(str58, "reviewed-pack-scheduler-1211", "bridgeSha256", "6a5c6f2da055763a79e2c3916c724897b16299477b522b5fb2f9228fc7f1698d").put(str63, vcVarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                                        kotlin.jvm.internal.m.e(strK24, str24);
                                        hg.l.H(file62, strK24);
                                    }
                                    boolean zG = pj.g(file19, obVar4.b(), q7Var10);
                                    if (zG) {
                                        File file63 = new File(file9.getParentFile(), "server-config-completion.json");
                                        String string13 = new JSONObject().put(str58, "smallships-common-schema5").put("originalValuesPreserved", true).put(str65, "config/smallships-common.mchost-original.toml").put(str50, false).toString();
                                        kotlin.jvm.internal.m.e(string13, str24);
                                        hg.l.H(file63, string13);
                                    }
                                    File file64 = new File(file9.getParentFile(), "server-environment-selection.json");
                                    String string14 = wbVar3.c().toString();
                                    kotlin.jvm.internal.m.e(string14, str24);
                                    hg.l.H(file64, string14);
                                    File file65 = new File(file9.getParentFile(), "server-required-libraries.json");
                                    String string15 = wbVar3.d().toString();
                                    kotlin.jvm.internal.m.e(string15, str24);
                                    hg.l.H(file65, string15);
                                    File file66 = new File(file9.getParentFile(), "server-environment-disabled-roots.json");
                                    String string16 = wbVar3.a().toString();
                                    kotlin.jvm.internal.m.e(string16, str24);
                                    hg.l.H(file66, string16);
                                    File file67 = new File(file9.getParentFile(), "override-mod-audit.json");
                                    String string17 = new JSONObject().put("entries", tbVar3.b()).put("warning", tbVar3.f4930e).put("qaNeoRuntimeDiscovery", false).put("deferredNeoDependencies", new JSONArray((Collection) wbVar3.b())).put("parentArchiveChecksum", new JSONObject().put("algorithm", n6Var.b().f3175a).put("value", n6Var.b().f3176b).put("publisherProvided", n6Var.b().f3177c)).toString();
                                    kotlin.jvm.internal.m.e(string17, str24);
                                    hg.l.H(file67, string17);
                                    nbVar2 = this;
                                    ob obVar6 = obVar4;
                                    nbVar2.f4421a = obVar6;
                                    nbVar2.f4422b = q7Var10;
                                    nbVar2.f4423c = str55;
                                    n6Var5 = n6Var4;
                                    nbVar2.f4424d = n6Var5;
                                    nbVar2.f4425e = file19;
                                    hVar5 = hVar4;
                                    nbVar2.f4426f = hVar5;
                                    nbVar2.C = null;
                                    nbVar2.D = null;
                                    nbVar2.E = null;
                                    nbVar2.F = null;
                                    nbVar2.G = null;
                                    nbVar2.H = null;
                                    nbVar2.K = zG;
                                    nbVar2.L = 7;
                                    aVar2 = aVar5;
                                    if (nbVar2.M.a(tc.E, cg.f.c(0L), cg.f.c(0L), "Installing " + q7Var10 + ' ' + str55 + (char) 8230, nbVar2) == aVar2) {
                                        return aVar2;
                                    }
                                    str66 = str55;
                                    z2 = zG;
                                    obVar5 = obVar6;
                                    if (q7Var10 == q7.f4674c) {
                                        File file68 = file19;
                                        aVar3 = aVar2;
                                        file26 = file68;
                                        hVar6 = hVar8;
                                        if (q7Var10 == q7.f4675d) {
                                            hfVar = new hf(z6Var);
                                            strB35 = obVar5.b();
                                            r2Var = new r2(hVar6, str66, null, 2);
                                            nbVar2.f4421a = obVar5;
                                            nbVar2.f4422b = q7Var10;
                                            nbVar2.f4423c = str66;
                                            nbVar2.f4424d = n6Var5;
                                            nbVar2.f4425e = file26;
                                            nbVar2.f4426f = hVar5;
                                            nbVar2.C = null;
                                            nbVar2.D = null;
                                            nbVar2.E = null;
                                            nbVar2.F = null;
                                            nbVar2.G = null;
                                            nbVar2.H = null;
                                            nbVar2.K = z2;
                                            nbVar2.L = 9;
                                            if (hfVar.a(file26, strB35, str66, r2Var, nbVar2) == aVar3) {
                                                return aVar3;
                                            }
                                        } else {
                                            eVarL = we.m.l(mVar);
                                            strB34 = obVar5.b();
                                            nbVar2.f4421a = obVar5;
                                            nbVar2.f4422b = q7Var10;
                                            nbVar2.f4423c = str66;
                                            nbVar2.f4424d = n6Var5;
                                            nbVar2.f4425e = file26;
                                            nbVar2.f4426f = hVar5;
                                            str68 = null;
                                            nbVar2.C = null;
                                            nbVar2.D = null;
                                            nbVar2.E = null;
                                            nbVar2.F = null;
                                            nbVar2.G = null;
                                            nbVar2.H = null;
                                            nbVar2.K = z2;
                                            nbVar2.L = 10;
                                            bh.e eVar = ug.p0.f33590a;
                                            q7Var11 = q7Var10;
                                            if (ug.e0.P(bh.d.f2868b, new gc(eVarL, q7Var11, strB34, str66, false, file26, null), nbVar2) == aVar3) {
                                                return aVar3;
                                            }
                                            file27 = file26;
                                            str69 = str66;
                                            hVar7 = hVar5;
                                            q7Var12 = q7Var11;
                                        }
                                        String str81 = n6Var.b().f3176b;
                                        if (kotlin.jvm.internal.m.a(n6Var.b().f3175a, "SHA-512") || !n6Var.b().f3177c) {
                                            str71 = str68;
                                        } else {
                                            str71 = str81;
                                        }
                                        strB37 = obVar5.b();
                                        numX34 = jg.x(obVar5.b(), q7Var12);
                                        if (numX34 != null) {
                                            throw new IllegalArgumentException(str);
                                        }
                                        shVarC = th.c(file27, str71, strB37, q7Var12, str69, numX34.intValue(), new z3(11, hVar7));
                                        file28 = file27;
                                        if (shVarC != null) {
                                            File file69 = new File(file28, "mchost-supplied-world-provenance.json");
                                            String strK25 = a4.a.k(new JSONObject().put(str62, true).put("format", "CONFIG_WORLD_TEMPLATES_SINGLE_REVIEWED").put("archiveSha512", n6Var.b().f3176b).put("filesImported", shVarC.c()).put("bytesImported", shVarC.a()).put("source", shVarC.d()).put("destination", shVarC.b()).put("sourceWorldPreserved", true).put("completeAuthorWorldImported", true).put("markerFabricated", false), "authorGuardModified", false, str50, false);
                                            kotlin.jvm.internal.m.e(strK25, str24);
                                            hg.l.H(file69, strK25);
                                        }
                                        return new we(file28, n6Var5);
                                    }
                                    feVarJ = we.m.j(mVar);
                                    strB36 = obVar5.b();
                                    aVar4 = aVar2;
                                    r2Var2 = new r2(hVar8, str66, null, 1);
                                    nbVar2.f4421a = obVar5;
                                    nbVar2.f4422b = q7Var10;
                                    nbVar2.f4423c = str66;
                                    nbVar2.f4424d = n6Var5;
                                    nbVar2.f4425e = file19;
                                    nbVar2.f4426f = hVar5;
                                    nbVar2.C = null;
                                    nbVar2.D = null;
                                    nbVar2.E = null;
                                    nbVar2.F = null;
                                    nbVar2.G = null;
                                    nbVar2.H = null;
                                    nbVar2.K = z2;
                                    nbVar2.L = 8;
                                    file26 = file19;
                                    if (feVarJ.d(file26, strB36, str66, r2Var2, nbVar2) == aVar4) {
                                        return aVar4;
                                    }
                                    str70 = str66;
                                    q7Var13 = q7Var10;
                                    hVar7 = hVar5;
                                    file27 = file26;
                                    str69 = str70;
                                    q7Var12 = q7Var13;
                                    str68 = null;
                                    String str82 = n6Var.b().f3176b;
                                    if (kotlin.jvm.internal.m.a(n6Var.b().f3175a, "SHA-512")) {
                                        str71 = str68;
                                    } else {
                                        str71 = str68;
                                    }
                                    strB37 = obVar5.b();
                                    numX34 = jg.x(obVar5.b(), q7Var12);
                                    if (numX34 != null) {
                                        throw new IllegalArgumentException(str);
                                    }
                                    shVarC = th.c(file27, str71, strB37, q7Var12, str69, numX34.intValue(), new z3(11, hVar7));
                                    file28 = file27;
                                    if (shVarC != null) {
                                        File file610 = new File(file28, "mchost-supplied-world-provenance.json");
                                        String strK26 = a4.a.k(new JSONObject().put(str62, true).put("format", "CONFIG_WORLD_TEMPLATES_SINGLE_REVIEWED").put("archiveSha512", n6Var.b().f3176b).put("filesImported", shVarC.c()).put("bytesImported", shVarC.a()).put("source", shVarC.d()).put("destination", shVarC.b()).put("sourceWorldPreserved", true).put("completeAuthorWorldImported", true).put("markerFabricated", false), "authorGuardModified", false, str50, false);
                                        kotlin.jvm.internal.m.e(strK26, str24);
                                        hg.l.H(file610, strK26);
                                    }
                                    return new we(file28, n6Var5);
                                }
                            }
                        }
                    }
                }
                return aVar5;
            case 1:
                n5.y(obj);
                file = file29;
                str3 = "normalInstaller";
                str = "Required value was null.";
                str2 = "runtimeCompatibilityCertified";
                file2 = new File(file, "modrinth.index.json");
                if (file2.isFile()) {
                    break;
                }
                throw new sc("INVALID_MANIFEST", "The archive has no valid modrinth.index.json.");
            case 2:
                n5.y(obj);
                objU = obj;
                file = file29;
                str3 = "normalInstaller";
                str = "Required value was null.";
                hVar8 = hVar8;
                str2 = "runtimeCompatibilityCertified";
                obVar = (ob) objU;
                vf.g gVarA2 = obVar.a();
                q7Var = (q7) gVarA2.f34445a;
                str4 = (String) gVarA2.f34446b;
                str5 = n6Var6.f4404i;
                if (str5 == null) {
                    break;
                }
                q7Var2 = n6Var6.j;
                if (q7Var2 == null) {
                    n6Var = n6Var6;
                    n6VarA = n6.a(n6Var, obVar.b(), q7Var, str4, null, 14591);
                    q7Var3 = q7Var;
                    tc tcVar4 = tc.f4931a;
                    Long lC7 = cg.f.c(0L);
                    Long lC8 = cg.f.c(0L);
                    nbVar2.f4421a = obVar;
                    nbVar2.f4422b = q7Var3;
                    nbVar2.f4423c = str4;
                    nbVar2.f4424d = n6VarA;
                    nbVar2.L = 3;
                    objA = nbVar2.M.a(tcVar4, lC7, lC8, "Checking loader compatibility…", nbVar2);
                    nbVar = nbVar2;
                    if (objA != aVar5) {
                        n6Var2 = n6VarA;
                        obVar2 = obVar;
                        str7 = str4;
                        strA = we.m.f(mVar4).f().a(q7Var3, obVar2.b(), str7);
                        if (strA == null) {
                            throw new sc("UNSUPPORTED", strA);
                        }
                        if (wf.m.e0(wf.d0.J(cg.f.b(17), cg.f.b(21), cg.f.b(25)), jg.x(obVar2.b(), q7Var3))) {
                            throw new sc("UNSUPPORTED", "Required Java runtime is not available.");
                        }
                        file3 = new File(file.getParentFile(), "prepared-server");
                        if (!file3.exists()) {
                            throw new IllegalArgumentException("Failed requirement.");
                        }
                        if (file3.mkdirs()) {
                            throw new IllegalStateException("Check failed.");
                        }
                        ag.h context2 = nbVar.getContext();
                        d dVar3 = d.f3458f;
                        sb sbVarI2 = d.i(file, obVar2, nbVar.Q, new z3(9, context2));
                        Object obj7 = o5.f4487a;
                        q7 q7VarF2 = o5.f(q7Var3, obVar2.b(), str7);
                        str8 = str7;
                        ag.c cVar2 = null;
                        lb lbVar3 = new lb(mVar4, cVar2, 0);
                        nb nbVar4 = nbVar;
                        File file310 = file;
                        str9 = "Check failed.";
                        af.k2 k2Var2 = new af.k2(mVar4, file310, q7VarF2, cVar2, 18);
                        lb lbVar4 = new lb(mVar4, cVar2, 1);
                        nbVar4.f4421a = obVar2;
                        nbVar4.f4422b = q7Var3;
                        nbVar4.f4423c = str8;
                        nbVar4.f4424d = n6Var2;
                        nbVar4.f4425e = file3;
                        nbVar4.f4426f = context2;
                        nbVar4.L = 4;
                        mVar = mVar4;
                        n6Var3 = n6Var2;
                        file4 = file310;
                        hVar = context2;
                        obVar3 = obVar2;
                        q7Var4 = q7Var3;
                        objP0 = dVar3.p0(sbVarI2, obVar3, nbVar4.Q, q7Var4, lbVar3, k2Var2, lbVar4, nbVar4);
                        nbVar2 = nbVar4;
                        if (objP0 != aVar5) {
                            str10 = str8;
                            file5 = file3;
                            n6Var4 = n6Var3;
                            tbVar = (tb) objP0;
                            wbVar = tbVar.f4926a;
                            listA = tbVar.a();
                            usableSpace = file5.getUsableSpace();
                            arrayList = (ArrayList) listA;
                            size = arrayList.size();
                            jB = 0;
                            i4 = 0;
                            while (i4 < size) {
                                Object obj8 = arrayList.get(i4);
                                i4++;
                                jB = ((jb) obj8).b() + jB;
                            }
                            if (usableSpace < jB + 536870912) {
                                throw new sc("INSUFFICIENT_STORAGE", "Not enough space for server files and loader reserve.");
                            }
                            File file311 = file5;
                            q7Var5 = q7Var4;
                            file6 = file311;
                            tbVar2 = tbVar;
                            wbVar2 = wbVar;
                            list = listA;
                            file7 = file4;
                            str11 = str2;
                            hVar2 = hVar;
                            hVar3 = hVar8;
                            i10 = 0;
                            obVar4 = obVar3;
                            it = arrayList.iterator();
                            str12 = str3;
                            i11 = 0;
                            str13 = str10;
                            mVar2 = mVar;
                        }
                    }
                    return aVar5;
                }
                n6Var = n6Var6;
                n6VarA = n6.a(n6Var, obVar.b(), q7Var, str4, null, 14591);
                q7Var3 = q7Var;
                tc tcVar5 = tc.f4931a;
                Long lC9 = cg.f.c(0L);
                Long lC10 = cg.f.c(0L);
                nbVar2.f4421a = obVar;
                nbVar2.f4422b = q7Var3;
                nbVar2.f4423c = str4;
                nbVar2.f4424d = n6VarA;
                nbVar2.L = 3;
                objA = nbVar2.M.a(tcVar5, lC9, lC10, "Checking loader compatibility…", nbVar2);
                nbVar = nbVar2;
                if (objA != aVar5) {
                    n6Var2 = n6VarA;
                    obVar2 = obVar;
                    str7 = str4;
                    strA = we.m.f(mVar4).f().a(q7Var3, obVar2.b(), str7);
                    if (strA == null) {
                        throw new sc("UNSUPPORTED", strA);
                    }
                    if (wf.m.e0(wf.d0.J(cg.f.b(17), cg.f.b(21), cg.f.b(25)), jg.x(obVar2.b(), q7Var3))) {
                        throw new sc("UNSUPPORTED", "Required Java runtime is not available.");
                    }
                    file3 = new File(file.getParentFile(), "prepared-server");
                    if (!file3.exists()) {
                        throw new IllegalArgumentException("Failed requirement.");
                    }
                    if (file3.mkdirs()) {
                        throw new IllegalStateException("Check failed.");
                    }
                    ag.h context3 = nbVar.getContext();
                    d dVar4 = d.f3458f;
                    sb sbVarI3 = d.i(file, obVar2, nbVar.Q, new z3(9, context3));
                    Object obj9 = o5.f4487a;
                    q7 q7VarF3 = o5.f(q7Var3, obVar2.b(), str7);
                    str8 = str7;
                    ag.c cVar3 = null;
                    lb lbVar5 = new lb(mVar4, cVar3, 0);
                    nb nbVar5 = nbVar;
                    File file312 = file;
                    str9 = "Check failed.";
                    af.k2 k2Var3 = new af.k2(mVar4, file312, q7VarF3, cVar3, 18);
                    lb lbVar6 = new lb(mVar4, cVar3, 1);
                    nbVar5.f4421a = obVar2;
                    nbVar5.f4422b = q7Var3;
                    nbVar5.f4423c = str8;
                    nbVar5.f4424d = n6Var2;
                    nbVar5.f4425e = file3;
                    nbVar5.f4426f = context3;
                    nbVar5.L = 4;
                    mVar = mVar4;
                    n6Var3 = n6Var2;
                    file4 = file312;
                    hVar = context3;
                    obVar3 = obVar2;
                    q7Var4 = q7Var3;
                    objP0 = dVar4.p0(sbVarI3, obVar3, nbVar5.Q, q7Var4, lbVar5, k2Var3, lbVar6, nbVar5);
                    nbVar2 = nbVar5;
                    if (objP0 != aVar5) {
                        str10 = str8;
                        file5 = file3;
                        n6Var4 = n6Var3;
                        tbVar = (tb) objP0;
                        wbVar = tbVar.f4926a;
                        listA = tbVar.a();
                        usableSpace = file5.getUsableSpace();
                        arrayList = (ArrayList) listA;
                        size = arrayList.size();
                        jB = 0;
                        i4 = 0;
                        while (i4 < size) {
                            Object obj10 = arrayList.get(i4);
                            i4++;
                            jB = ((jb) obj10).b() + jB;
                        }
                        if (usableSpace < jB + 536870912) {
                            throw new sc("INSUFFICIENT_STORAGE", "Not enough space for server files and loader reserve.");
                        }
                        File file313 = file5;
                        q7Var5 = q7Var4;
                        file6 = file313;
                        tbVar2 = tbVar;
                        wbVar2 = wbVar;
                        list = listA;
                        file7 = file4;
                        str11 = str2;
                        hVar2 = hVar;
                        hVar3 = hVar8;
                        i10 = 0;
                        obVar4 = obVar3;
                        it = arrayList.iterator();
                        str12 = str3;
                        i11 = 0;
                        str13 = str10;
                        mVar2 = mVar;
                    }
                }
                return aVar5;
                while (it.hasNext()) {
                    next = it.next();
                    aVar = aVar5;
                    i12 = i11 + 1;
                    if (i11 < 0) {
                        th.N();
                        throw null;
                    }
                    jb jbVar2 = (jb) next;
                    ug.e0.o(nbVar2.getContext());
                    File fileT2 = sj.t(file6, jbVar2.c());
                    z6 z6Var3 = (z6) mVar2.f35031a;
                    kb kbVar2 = new kb(hVar3, i11, list, null);
                    nbVar2.f4421a = obVar4;
                    nbVar2.f4422b = q7Var5;
                    nbVar2.f4423c = str13;
                    nbVar2.f4424d = n6Var4;
                    nbVar2.f4425e = file6;
                    nbVar2.f4426f = hVar2;
                    nbVar2.C = tbVar2;
                    nbVar2.D = wbVar2;
                    nbVar2.E = list;
                    nbVar2.F = mVar2;
                    nbVar2.G = hVar3;
                    nbVar2.H = it;
                    i10 = i10;
                    nbVar2.I = i10;
                    i11 = i12;
                    nbVar2.J = i11;
                    list2 = list;
                    nbVar2.L = 5;
                    mVar3 = mVar2;
                    it2 = it;
                    objE = z6Var3.e(jbVar2, fileT2, kbVar2, nbVar2);
                    aVar5 = aVar;
                    if (objE == aVar5) {
                        return aVar5;
                    }
                    mVar2 = mVar3;
                    list = list2;
                    it = it2;
                }
                tcVar = tc.D;
                lC = cg.f.c(0L);
                lC2 = cg.f.c(0L);
                nbVar2.f4421a = obVar4;
                nbVar2.f4422b = q7Var5;
                nbVar2.f4423c = str13;
                nbVar2.f4424d = n6Var4;
                nbVar2.f4425e = file6;
                nbVar2.f4426f = hVar2;
                nbVar2.C = tbVar2;
                nbVar2.D = wbVar2;
                nbVar2.E = null;
                nbVar2.F = null;
                nbVar2.G = null;
                nbVar2.H = null;
                nbVar2.L = 6;
                hVar4 = hVar2;
                file8 = file6;
                if (nbVar2.M.a(tcVar, lC, lC2, "Applying server configuration…", nbVar2) == aVar5) {
                    return aVar5;
                }
                q7Var6 = q7Var5;
                str14 = str13;
                tbVar3 = tbVar2;
                file9 = file7;
                sj.n(file9, file8, tbVar3.c(), new z3(10, hVar4));
                strB = obVar4.b();
                numX = jg.x(obVar4.b(), q7Var6);
                if (numX != null) {
                    throw new IllegalArgumentException(str);
                }
                q7Var7 = q7Var6;
                listA2 = ig.f3992a.a(file8, strB, q7Var7, str14, numX.intValue());
                zIsEmpty = listA2.isEmpty();
                str15 = "otherEntryPayloadsUnchanged";
                str16 = "changedAnnotations";
                str17 = "bytecodeChanged";
                str18 = "resultSha256";
                str19 = "originalSha256";
                str20 = "originalBackup";
                wb wbVar4 = wbVar2;
                str21 = "recipe";
                if (zIsEmpty) {
                    wf wfVar9 = (wf) wf.m.E0(listA2);
                    File file314 = new File(file8, "mchost-datapack-validator-compatibility.json");
                    str22 = str12;
                    str23 = str11;
                    String string18 = new JSONObject().put(str22, true).put(str23, false).put("symlinkValidationPreserved", true).put("recipe", wfVar9.f()).put("originalSha256", wfVar9.d()).put("resultSha256", wfVar9.g()).put("originalBackup", wfVar9.c()).put("bytecodeChanged", true).put("changedAnnotations", 0).put("otherEntryPayloadsUnchanged", wfVar9.e()).put("ownBridgeSha256", "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f").toString();
                    str24 = str72;
                    kotlin.jvm.internal.m.e(string18, str24);
                    hg.l.H(file314, string18);
                } else {
                    str22 = str12;
                    str23 = str11;
                    str24 = str72;
                }
                strB2 = obVar4.b();
                numX2 = jg.x(obVar4.b(), q7Var7);
                if (numX2 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA3 = xh.f5301a.a(file8, strB2, q7Var7, str14, numX2.intValue());
                file10 = file8;
                str25 = str14;
                if (listA3.isEmpty()) {
                    File file315 = new File(file10, "mchost-waila-client-plugin-compatibility.json");
                    JSONObject jSONObjectPut11 = new JSONObject().put(str22, true).put(str23, false).put("serverGameplayClassesPreserved", true);
                    jSONArray11 = new JSONArray();
                    it8 = listA3.iterator();
                    while (it8.hasNext()) {
                        Iterator it14 = it8;
                        wf wfVar10 = (wf) it8.next();
                        jSONArray11.put(new JSONObject().put("recipe", wfVar10.f()).put("originalSha256", wfVar10.d()).put("resultSha256", wfVar10.g()).put("originalBackup", wfVar10.c()).put("bytecodeChanged", wfVar10.f5212h).put("otherEntryPayloadsUnchanged", wfVar10.e()));
                        str22 = str22;
                        it8 = it14;
                        file10 = file10;
                    }
                    file11 = file10;
                    str26 = str22;
                    String string19 = jSONObjectPut11.put("repairs", jSONArray11).toString();
                    kotlin.jvm.internal.m.e(string19, str24);
                    hg.l.H(file315, string19);
                } else {
                    file11 = file10;
                    str26 = str22;
                }
                Object obj11 = bh.f3315a;
                strB3 = obVar4.b();
                numX3 = jg.x(obVar4.b(), q7Var7);
                if (numX3 != null) {
                    throw new IllegalArgumentException(str);
                }
                file12 = file11;
                listA4 = bh.a(file12, strB3, q7Var7, str25, numX3.intValue());
                if (listA4.isEmpty()) {
                    File file316 = new File(file12, "mchost-mainhttp-bootstrap-compatibility.json");
                    str27 = str26;
                    str29 = str23;
                    JSONObject jSONObjectPut12 = new JSONObject().put(str27, true).put(str29, false).put("realProvidersAndActivationCallbacksPreserved", true);
                    jSONArray10 = new JSONArray();
                    it7 = listA4.iterator();
                    while (it7.hasNext()) {
                        wf wfVar11 = (wf) it7.next();
                        File file317 = file12;
                        String str710 = str16;
                        jSONArray10.put(new JSONObject().put("recipe", wfVar11.f()).put("originalSha256", wfVar11.d()).put("resultSha256", wfVar11.g()).put("originalBackup", wfVar11.c()).put(str17, true).put(str710, 0).put("otherEntryPayloadsUnchanged", wfVar11.e()));
                        it7 = it7;
                        str17 = str17;
                        str16 = str710;
                        file12 = file317;
                    }
                    file13 = file12;
                    str28 = str16;
                    str30 = str17;
                    String string20 = jSONObjectPut12.put("repairs", jSONArray10).toString();
                    kotlin.jvm.internal.m.e(string20, str24);
                    hg.l.H(file316, string20);
                } else {
                    file13 = file12;
                    str27 = str26;
                    str28 = str16;
                    str29 = str23;
                    str30 = "bytecodeChanged";
                }
                strB4 = obVar4.b();
                numX4 = jg.x(obVar4.b(), q7Var7);
                if (numX4 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA5 = hg.f3908a.a(file13, strB4, q7Var7, str25, numX4.intValue());
                file14 = file13;
                str31 = "allAuthorClassesUnchanged";
                if (listA5.isEmpty()) {
                    File file318 = new File(file14, "mchost-client-render-mixin-role.json");
                    JSONObject jSONObjectPut13 = new JSONObject().put(str27, true).put(str29, false).put("allAuthorClassesUnchanged", true).put("serverCommonMixinsPreserved", true);
                    jSONArray9 = new JSONArray();
                    it6 = listA5.iterator();
                    while (it6.hasNext()) {
                        Iterator it15 = it6;
                        wf wfVar12 = (wf) it6.next();
                        jSONArray9.put(new JSONObject().put("recipe", wfVar12.f()).put("originalSha256", wfVar12.d()).put("resultSha256", wfVar12.g()).put("originalBackup", wfVar12.c()).put(str30, wfVar12.f5212h).put(str28, wfVar12.f5211g).put("otherEntryPayloadsUnchanged", wfVar12.e()));
                        str27 = str27;
                        it6 = it15;
                        str29 = str29;
                        str31 = str31;
                    }
                    str32 = str31;
                    str33 = str27;
                    str34 = str29;
                    String string21 = jSONObjectPut13.put("repairs", jSONArray9).toString();
                    kotlin.jvm.internal.m.e(string21, str24);
                    hg.l.H(file318, string21);
                } else {
                    str32 = "allAuthorClassesUnchanged";
                    str33 = str27;
                    str34 = str29;
                }
                hhVar = hh.f3909a;
                strB5 = obVar4.b();
                numX5 = jg.x(obVar4.b(), q7Var7);
                if (numX5 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA6 = hhVar.a(file14, strB5, q7Var7, str25, numX5.intValue());
                kgVar = kg.f4166a;
                strB6 = obVar4.b();
                numX6 = jg.x(obVar4.b(), q7Var7);
                if (numX6 != null) {
                    throw new IllegalArgumentException(str);
                }
                arrayListA0 = wf.m.A0(kgVar.a(file14, strB6, q7Var7, str25, numX6.intValue()), listA6);
                if (arrayListA0.isEmpty()) {
                    jSONArray8 = new JSONArray();
                    size3 = arrayListA0.size();
                    while (i14 < size3) {
                        gh ghVar2 = (gh) arrayListA0.get(i14);
                        jSONArray8.put(new JSONObject().put("recipe", ghVar2.e()).put("originalSha256", ghVar2.c()).put("resultSha256", ghVar2.f()).put("originalBackup", ghVar2.b()).put("changedEntries", new JSONArray((Collection) ghVar2.a())).put("otherEntryPayloadsUnchanged", ghVar2.d()).put("changedClasses", 0).put(str28, 0).put(str30, false).put(str32, true).put("allBiomeTagsUnchanged", true).put("allNestedProvidersUnchanged", true));
                        arrayListA0 = arrayListA0;
                        size3 = size3;
                    }
                    File file319 = new File(file14, "mchost-passive-forge-data-compatibility.json");
                    str35 = str33;
                    str36 = str34;
                    String string22 = new JSONObject().put(str35, true).put(str36, false).put("repairs", jSONArray8).toString();
                    kotlin.jvm.internal.m.e(string22, str24);
                    hg.l.H(file319, string22);
                } else {
                    str35 = str33;
                    str36 = str34;
                }
                strB7 = obVar4.b();
                numX7 = jg.x(obVar4.b(), q7Var7);
                if (numX7 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA7 = fh.f3717a.a(r7, strB7, q7Var7, str25, numX7.intValue());
                q7Var8 = q7Var7;
                str37 = str25;
                if (listA7.isEmpty()) {
                    File file320 = new File(file14, "mchost-neoforge-client-entrypoint-compatibility.json");
                    JSONObject jSONObjectPut14 = new JSONObject().put(str35, true).put(str36, false).put("serverDataAndCodePreserved", true);
                    jSONArray7 = new JSONArray();
                    it5 = listA7.iterator();
                    while (it5.hasNext()) {
                        Iterator it16 = it5;
                        wf wfVar13 = (wf) it5.next();
                        jSONArray7.put(new JSONObject().put("recipe", wfVar13.f()).put("originalSha256", wfVar13.d()).put("resultSha256", wfVar13.g()).put("originalBackup", wfVar13.c()).put(str30, wfVar13.f5212h).put(str28, wfVar13.f5211g).put("otherEntryPayloadsUnchanged", wfVar13.e()));
                        str35 = str35;
                        it5 = it16;
                        str37 = str37;
                    }
                    str38 = str35;
                    str39 = str37;
                    String string23 = jSONObjectPut14.put("repairs", jSONArray7).toString();
                    kotlin.jvm.internal.m.e(string23, str24);
                    hg.l.H(file320, string23);
                } else {
                    str38 = str35;
                    str39 = str37;
                }
                strB8 = obVar4.b();
                numX8 = jg.x(obVar4.b(), q7Var8);
                if (numX8 != null) {
                    throw new IllegalArgumentException(str);
                }
                file15 = file14;
                str40 = str39;
                listD = e1.d(file15, strB8, q7Var8, str40, numX8.intValue());
                if (listD.isEmpty()) {
                    File file321 = new File(file15, "mchost-client-event-subscriber-compatibility.json");
                    String str711 = str38;
                    str42 = str711;
                    str67 = str36;
                    JSONObject jSONObjectPut15 = new JSONObject().put(str711, true).put(str67, false);
                    jSONArray6 = new JSONArray();
                    while (r32.hasNext()) {
                        String str712 = str67;
                        jSONArray6.put(new JSONObject().put("recipe", wfVar6.f()).put("originalSha256", wfVar6.d()).put("resultSha256", wfVar6.g()).put("originalBackup", wfVar6.c()).put(str30, wfVar6.f5212h).put(str28, wfVar6.f5211g).put("otherEntryPayloadsUnchanged", wfVar6.e()));
                        file15 = file15;
                        str40 = str40;
                        str67 = str712;
                    }
                    str36 = str67;
                    file16 = file15;
                    str41 = str40;
                    String string24 = jSONObjectPut15.put("repairs", jSONArray6).toString();
                    kotlin.jvm.internal.m.e(string24, str24);
                    hg.l.H(file321, string24);
                } else {
                    file16 = file15;
                    str41 = str40;
                    str42 = str38;
                }
                strB9 = obVar4.b();
                numX9 = jg.x(obVar4.b(), q7Var8);
                if (numX9 != null) {
                    throw new IllegalArgumentException(str);
                }
                file17 = file16;
                str43 = str41;
                listB = nh.b(file17, strB9, q7Var8, str43, numX9.intValue());
                if (listB.isEmpty()) {
                    File file410 = new File(file17, "mchost-scoreboard-lifecycle-compatibility.json");
                    JSONObject jSONObjectPut16 = new JSONObject().put(str42, true).put(str36, false).put("ownBridgeSha256", "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a");
                    jSONArray5 = new JSONArray();
                    it4 = listB.iterator();
                    while (it4.hasNext()) {
                        Iterator it17 = it4;
                        wf wfVar14 = (wf) it4.next();
                        jSONArray5.put(new JSONObject().put("recipe", wfVar14.f()).put("originalSha256", wfVar14.d()).put("resultSha256", wfVar14.g()).put("originalBackup", wfVar14.c()).put(str30, wfVar14.f5212h).put(str28, wfVar14.f5211g).put("otherEntryPayloadsUnchanged", wfVar14.e()));
                        file17 = file17;
                        it4 = it17;
                        str43 = str43;
                    }
                    file18 = file17;
                    str44 = str43;
                    String string25 = jSONObjectPut16.put("repairs", jSONArray5).toString();
                    kotlin.jvm.internal.m.e(string25, str24);
                    hg.l.H(file410, string25);
                } else {
                    file18 = file17;
                    str44 = str43;
                }
                strB10 = obVar4.b();
                numX10 = jg.x(obVar4.b(), q7Var8);
                if (numX10 != null) {
                    throw new IllegalArgumentException(str);
                }
                file19 = file18;
                str45 = str44;
                listB2 = g1.b(file19, strB10, q7Var8, str45, numX10.intValue());
                if (listB2.isEmpty()) {
                    jSONArray3 = new JSONArray();
                    while (r32.hasNext()) {
                        String str713 = str45;
                        q7 q7Var15 = q7Var8;
                        JSONObject jSONObjectPut17 = new JSONObject().put("recipe", wfVar8.f()).put("originalSha256", wfVar8.d()).put(str18, wfVar8.g()).put(str20, wfVar8.c());
                        jSONArray4 = new JSONArray();
                        while (r37.hasNext()) {
                            jSONArray4.put(new JSONObject().put("classPath", vfVar.a()).put("originalClassSha256", vfVar.b()).put("patchClassSha256", vfVar.c()));
                            str20 = str20;
                            str18 = str18;
                        }
                        jSONArray3.put(jSONObjectPut17.put("classPatches", jSONArray4).put("otherEntryPayloadsUnchanged", wfVar8.e()).put("changedMethodAnnotations", 1).put(str30, false).put("serverFireLogicRetained", true).put("wholeMixinMovedOrRemoved", false));
                        q7Var8 = q7Var15;
                        str45 = str713;
                        str20 = str20;
                        str18 = str18;
                    }
                    str46 = str18;
                    str47 = str20;
                    q7Var9 = q7Var8;
                    str48 = str45;
                    File file411 = new File(file19, "mchost-client-method-role-compatibility.json");
                    str49 = str42;
                    str50 = str36;
                    String string26 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray3).toString();
                    kotlin.jvm.internal.m.e(string26, str24);
                    hg.l.H(file411, string26);
                } else {
                    str46 = "resultSha256";
                    str47 = "originalBackup";
                    q7Var9 = q7Var8;
                    str48 = str45;
                    str49 = str42;
                    str50 = str36;
                }
                List list6 = gg.f3814a;
                strB11 = obVar4.b();
                q7Var10 = q7Var9;
                numX11 = jg.x(obVar4.b(), q7Var10);
                if (numX11 != null) {
                    throw new IllegalArgumentException(str);
                }
                str51 = str48;
                listA8 = gg.a(file19, strB11, q7Var10, str51, numX11.intValue());
                if (listA8.isEmpty()) {
                    jSONArray = new JSONArray();
                    it3 = listA8.iterator();
                    while (it3.hasNext()) {
                        eg egVar2 = (eg) it3.next();
                        Iterator it18 = it3;
                        String str714 = str51;
                        String str715 = str19;
                        JSONObject jSONObjectPut18 = new JSONObject().put(str21, egVar2.j()).put(str19, egVar2.g()).put(str46, egVar2.k()).put(str47, egVar2.e()).put("classPath", egVar2.d()).put("originalClassSha256", egVar2.f()).put("patchClassSha256", egVar2.i()).put(str15, egVar2.h());
                        jSONArray2 = new JSONArray();
                        String str716 = str15;
                        arrayList2 = (ArrayList) egVar2.c();
                        size2 = arrayList2.size();
                        String str83 = str21;
                        i13 = 0;
                        while (i13 < size2) {
                            Object obj12 = arrayList2.get(i13);
                            i13++;
                            cg cgVar2 = (cg) obj12;
                            jSONArray2.put(new JSONObject().put("classPath", cgVar2.a()).put("originalClassSha256", cgVar2.b()).put("patchClassSha256", cgVar2.c()));
                            size2 = size2;
                            arrayList2 = arrayList2;
                        }
                        jSONArray.put(jSONObjectPut18.put("classPatches", jSONArray2).put(str28, egVar2.b()).put(str30, egVar2.a()));
                        it3 = it18;
                        str19 = str715;
                        str51 = str714;
                        str21 = str83;
                        str15 = str716;
                    }
                    str52 = str19;
                    str53 = str21;
                    str54 = str51;
                    File file412 = new File(file19, "mchost-common-config-field-compatibility.json");
                    String string110 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray).toString();
                    kotlin.jvm.internal.m.e(string110, str24);
                    hg.l.H(file412, string110);
                } else {
                    str52 = "originalSha256";
                    str53 = "recipe";
                    str54 = str51;
                }
                strB12 = obVar4.b();
                numX12 = jg.x(obVar4.b(), q7Var10);
                if (numX12 != null) {
                    throw new IllegalArgumentException(str);
                }
                str55 = str54;
                rjVarD = sj.d(file19, strB12, q7Var10, str55, numX12.intValue());
                if (rjVarD != null) {
                    File file413 = new File(file19, "mchost-stacc-compatibility.json");
                    str57 = str52;
                    str58 = str53;
                    JSONObject jSONObjectPut19 = s.f0.t(str58, "reviewed-stacc-153-original-field-annotation", str57, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f").put(str46, "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649");
                    String strA4 = rjVarD.a();
                    str59 = str47;
                    str56 = "changedClasses";
                    String strK27 = a4.a.k(jSONObjectPut19.put(str59, strA4).put("originalJarCount", rjVarD.b()).put("otherOriginalJarsUnchanged", true).put(str56, 1).put(str28, 1).put(str30, false), str49, true, str50, false);
                    kotlin.jvm.internal.m.e(strK27, str24);
                    hg.l.H(file413, strK27);
                } else {
                    str56 = r12;
                    str57 = str52;
                    str58 = str53;
                    str59 = str47;
                }
                strB13 = obVar4.b();
                numX13 = jg.x(obVar4.b(), q7Var10);
                if (numX13 != null) {
                    throw new IllegalArgumentException(str);
                }
                uVarE = v.e(file19, strB13, q7Var10, str55, numX13.intValue());
                if (uVarE != null) {
                    File file414 = new File(file19, "mchost-besmirchment-compatibility.json");
                    str61 = str46;
                    str60 = "otherOriginalJarsUnchanged";
                    String string111 = s.f0.t(str58, "author-besmirchment-1201-2-common-annotations", str57, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83").put(str61, "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3").put(str59, uVarE.a()).put("originalJarCount", uVarE.b()).put(str60, true).put(str56, 13).put(str28, 14).put(str30, false).put(str49, true).put("authorCommit", "0160a86e8981736daaa8647ea501d2404d41fadf").put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string111, str24);
                    hg.l.H(file414, string111);
                } else {
                    str60 = r1;
                    str61 = str46;
                }
                LinkedHashMap linkedHashMap2 = wh.f5216a;
                strB14 = obVar4.b();
                numX14 = jg.x(obVar4.b(), q7Var10);
                if (numX14 != null) {
                    throw new IllegalArgumentException(str);
                }
                vhVarA = wh.a(file19, strB14, q7Var10, str55, numX14.intValue());
                if (vhVarA != null) {
                    File file415 = new File(file19, "mchost-truncated-directory-recovery.json");
                    JSONObject jSONObjectPut110 = new JSONObject().put(str58, vhVarA.c()).put(str57, vhVarA.b()).put(str61, vhVarA.d()).put(str59, vhVarA.a()).put("allEntryPayloadsUnchanged", true).put(str30, false).put(str60, true);
                    str62 = str49;
                    String strK28 = a4.a.k(jSONObjectPut110, str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK28, str24);
                    hg.l.H(file415, strK28);
                } else {
                    str62 = str49;
                }
                List list7 = o3.f4484a;
                strB15 = obVar4.b();
                numX15 = jg.x(obVar4.b(), q7Var10);
                if (numX15 != null) {
                    throw new IllegalArgumentException(str);
                }
                m3VarA = o3.a(file19, strB15, q7Var10, str55, numX15.intValue());
                if (m3VarA != null) {
                    File file416 = new File(file9.getParentFile(), "dedicated-server-compatibility.json");
                    str63 = "originalJarCount";
                    String strK29 = a4.a.k(new JSONObject().put(str58, m3VarA.d()).put("originalModSha512", m3VarA.c()).put("bridgeSha256", m3VarA.a()).put(str63, m3VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK29, str24);
                    hg.l.H(file416, strK29);
                } else {
                    str63 = r2;
                }
                strB16 = obVar4.b();
                numX16 = jg.x(obVar4.b(), q7Var10);
                if (numX16 != null) {
                    throw new IllegalArgumentException(str);
                }
                b1VarB = c1.b(file19, strB16, q7Var10, str55, numX16.intValue());
                if (b1VarB != null) {
                    File file417 = new File(file9.getParentFile(), "completeconfig-server-field-compatibility.json");
                    String strK30 = a4.a.k(s.f0.t(str58, "reviewed-completeconfig-250-server-checkbox-field", "bridgeSha256", "48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8").put(str63, b1VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK30, str24);
                    hg.l.H(file417, strK30);
                }
                strB17 = obVar4.b();
                numX17 = jg.x(obVar4.b(), q7Var10);
                if (numX17 != null) {
                    throw new IllegalArgumentException(str);
                }
                hiVarC = ii.c(file19, strB17, q7Var10, str55, numX17.intValue());
                if (hiVarC != null) {
                    File file418 = new File(file9.getParentFile(), "reviewed-ryo-023-unreachable-client-signatures.json");
                    String strK31 = a4.a.k(s.f0.t(str58, "reviewed-ryo-023-unreachable-client-signatures", "bridgeSha256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f").put(str63, hiVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK31, str24);
                    hg.l.H(file418, strK31);
                }
                strB18 = obVar4.b();
                numX18 = jg.x(obVar4.b(), q7Var10);
                if (numX18 != null) {
                    throw new IllegalArgumentException(str);
                }
                k3VarH = l3.h(file19, strB18, q7Var10, str55, numX18.intValue());
                if (k3VarH != null) {
                    File file419 = new File(file9.getParentFile(), "reviewed-dh-221-forge-server-listeners.json");
                    String strK32 = a4.a.k(s.f0.t(str58, "reviewed-dh-221-forge-server-listeners", "bridgeSha256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd").put(str63, k3VarH.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK32, str24);
                    hg.l.H(file419, strK32);
                }
                strB19 = obVar4.b();
                numX19 = jg.x(obVar4.b(), q7Var10);
                if (numX19 != null) {
                    throw new IllegalArgumentException(str);
                }
                i3VarC = j3.c(file19, strB19, q7Var10, str55, numX19.intValue());
                if (i3VarC != null) {
                    file25 = new File(file19, "mchost-dh210-compatibility.json");
                    if (file25.createNewFile()) {
                        throw new IllegalStateException(str9);
                    }
                    String strK33 = a4.a.k(s.f0.t(str58, "reviewed-dh-210-forge-server-listeners", "bridgeSha256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a").put(str63, i3VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK33, str24);
                    hg.l.H(file25, strK33);
                }
                str64 = str9;
                strB20 = obVar4.b();
                numX20 = jg.x(obVar4.b(), q7Var10);
                if (numX20 != null) {
                    throw new IllegalArgumentException(str);
                }
                e0VarE = f0.e(file19, strB20, q7Var10, str55, numX20.intValue());
                if (e0VarE != null) {
                    File file510 = new File(file9.getParentFile(), "cbc-server-visual-compatibility.json");
                    String strK34 = a4.a.k(s.f0.t(str58, "reviewed-cbc-510-server-visual-linkage", "bridgeSha256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab").put(str63, e0VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK34, str24);
                    hg.l.H(file510, strK34);
                }
                strB21 = obVar4.b();
                numX21 = jg.x(obVar4.b(), q7Var10);
                if (numX21 != null) {
                    throw new IllegalArgumentException(str);
                }
                m5VarC = n5.c(file19, strB21, q7Var10, str55, numX21.intValue());
                if (m5VarC != null) {
                    File file511 = new File(file9.getParentFile(), "lan-client-methods-compatibility.json");
                    String strK35 = a4.a.k(s.f0.t(str58, "reviewed-lan-176-client-method-linkage", "bridgeSha256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa").put(str63, m5VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK35, str24);
                    hg.l.H(file511, strK35);
                }
                strB22 = obVar4.b();
                numX22 = jg.x(obVar4.b(), q7Var10);
                if (numX22 != null) {
                    throw new IllegalArgumentException(str);
                }
                z4VarG = a5.g(file19, strB22, q7Var10, str55, numX22.intValue());
                if (z4VarG != null) {
                    File file512 = new File(file9.getParentFile(), "forge-lan-client-methods-compatibility.json");
                    String strK110 = a4.a.k(s.f0.t(str58, "reviewed-forge-lan-176-client-method-linkage", "bridgeSha256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f").put(str63, z4VarG.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK110, str24);
                    hg.l.H(file512, strK110);
                }
                strB23 = obVar4.b();
                numX23 = jg.x(obVar4.b(), q7Var10);
                if (numX23 != null) {
                    throw new IllegalArgumentException(str);
                }
                mjVarB = nj.b(file19, strB23, q7Var10, str55, numX23.intValue());
                if (mjVarB != null) {
                    File file513 = new File(file9.getParentFile(), "skeletal-server-render-compatibility.json");
                    String strK111 = a4.a.k(s.f0.t(str58, "reviewed-skeletal-133-server-render-role", "bridgeSha256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe").put(str63, mjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111, str24);
                    hg.l.H(file513, strK111);
                }
                strB24 = obVar4.b();
                numX24 = jg.x(obVar4.b(), q7Var10);
                if (numX24 != null) {
                    throw new IllegalArgumentException(str);
                }
                w5VarA = x5.a(file19, strB24, q7Var10, str55, numX24.intValue());
                if (w5VarA != null) {
                    file24 = new File(file19, "mchost-minemenu-keys-compatibility.json");
                    if (file24.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK112 = a4.a.k(s.f0.t(str58, "reviewed-minemenu-1123-client-key-reflection", "bridgeSha256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d").put(str63, w5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK112, str24);
                    hg.l.H(file24, strK112);
                }
                strB25 = obVar4.b();
                numX25 = jg.x(obVar4.b(), q7Var10);
                if (numX25 != null) {
                    throw new IllegalArgumentException(str);
                }
                ocVarC = pc.c(file19, strB25, q7Var10, str55, numX25.intValue());
                if (ocVarC != null) {
                    file23 = new File(file19, "mchost-original-armor-contract.json");
                    if (file23.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK113 = a4.a.k(s.f0.t(str58, "reviewed-original-armor-name-contract", "bridgeSha256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb").put(str63, ocVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK113, str24);
                    hg.l.H(file23, strK113);
                }
                strB26 = obVar4.b();
                numX26 = jg.x(obVar4.b(), q7Var10);
                if (numX26 != null) {
                    throw new IllegalArgumentException(str);
                }
                qcVarE = rc.e(file19, strB26, q7Var10, str55, numX26.intValue());
                if (qcVarE != null) {
                    file22 = new File(file19, "mchost-original-service-discovery.json");
                    if (file22.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK114 = a4.a.k(s.f0.t(str58, "reviewed-original-service-loader-choice", "bridgeSha256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da").put(str63, qcVarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK114, str24);
                    hg.l.H(file22, strK114);
                }
                strB27 = obVar4.b();
                numX27 = jg.x(obVar4.b(), q7Var10);
                if (numX27 != null) {
                    throw new IllegalArgumentException(str);
                }
                f1VarA = g1.a(file19, strB27, q7Var10, str55, numX27.intValue());
                if (f1VarA != null) {
                    file21 = new File(file19, "mchost-core38-watcher-lifecycle.json");
                    if (file21.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK115 = a4.a.k(s.f0.t(str58, "reviewed-core38-watcher-121-shutdown", "bridgeSha256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c").put(str63, f1VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK115, str24);
                    hg.l.H(file21, strK115);
                }
                strB28 = obVar4.b();
                numX28 = jg.x(obVar4.b(), q7Var10);
                if (numX28 != null) {
                    throw new IllegalArgumentException(str);
                }
                d1VarC = e1.c(file19, strB28, q7Var10, str55, numX28.intValue());
                if (d1VarC != null) {
                    File file514 = new File(file9.getParentFile(), "skeleton-server-config-directory-compatibility.json");
                    String strK116 = a4.a.k(s.f0.t(str58, "reviewed-skeleton-101-server-config-directory", "bridgeSha256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a").put(str63, d1VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK116, str24);
                    hg.l.H(file514, strK116);
                }
                strB29 = obVar4.b();
                numX29 = jg.x(obVar4.b(), q7Var10);
                if (numX29 != null) {
                    throw new IllegalArgumentException(str);
                }
                s5VarB = t5.b(file19, strB29, q7Var10, str55, numX29.intValue());
                if (s5VarB != null) {
                    File file515 = new File(file9.getParentFile(), "mana-optional-integration-compatibility.json");
                    String strK117 = a4.a.k(s.f0.t(str58, "reviewed-mana-103-optional-provider-presence", "bridgeSha256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3").put(str63, s5VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK117, str24);
                    hg.l.H(file515, strK117);
                }
                strB30 = obVar4.b();
                numX30 = jg.x(obVar4.b(), q7Var10);
                if (numX30 != null) {
                    throw new IllegalArgumentException(str);
                }
                i5VarE = j5.e(file19, strB30, q7Var10, str55, numX30.intValue());
                if (i5VarE != null) {
                    File file516 = new File(file9.getParentFile(), "jamlib-server-menu-compatibility.json");
                    String strK118 = a4.a.k(s.f0.t(str58, "reviewed-jamlib-107-server-menu-linkage", "bridgeSha256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594").put(str63, i5VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK118, str24);
                    hg.l.H(file516, strK118);
                }
                strB31 = obVar4.b();
                numX31 = jg.x(obVar4.b(), q7Var10);
                if (numX31 != null) {
                    throw new IllegalArgumentException(str);
                }
                gjVarB = hj.b(file19, strB31, q7Var10, str55, numX31.intValue());
                if (gjVarB != null) {
                    File file517 = new File(file9.getParentFile(), "server-player-selector-compatibility.json");
                    String strK119 = a4.a.k(s.f0.t(str58, "reviewed-server-player-selector153", "bridgeSha256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784").put(str63, gjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK119, str24);
                    hg.l.H(file517, strK119);
                }
                Object obj13 = mc.f4330a;
                strB32 = obVar4.b();
                numX32 = jg.x(obVar4.b(), q7Var10);
                if (numX32 != null) {
                    throw new IllegalArgumentException(str);
                }
                lcVarA = mc.a(file19, strB32, q7Var10, str55, numX32.intValue());
                if (lcVarA != null) {
                    File file518 = new File(file9.getParentFile(), "optional-datapack-condition-compatibility.json");
                    str65 = str59;
                    String string112 = s.f0.t(str58, "reviewed-optional-apotheosis-module-conditions", str57, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32").put(str61, lcVarA.c()).put("changedResources", lcVarA.a()).put("otherEntriesUnchanged", true).put(str65, lcVarA.b()).put(str62, true).put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string112, str24);
                    hg.l.H(file518, string112);
                } else {
                    str65 = str59;
                }
                Set set5 = n0.f4367a;
                strB33 = obVar4.b();
                numX33 = jg.x(obVar4.b(), q7Var10);
                if (numX33 != null) {
                    throw new IllegalArgumentException(str);
                }
                m0VarA = n0.a(file19, strB33, q7Var10, str55, numX33.intValue());
                if (m0VarA != null) {
                    File file519 = new File(file9.getParentFile(), "chunk-request-compatibility.json");
                    String strK210 = a4.a.k(new JSONObject().put(str58, m0VarA.c()).put("bridgeSha256", m0VarA.a()).put(str63, m0VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK210, str24);
                    hg.l.H(file519, strK210);
                }
                file20 = new File(file19, "mchost-lifecycle-compatibility.json");
                if (file20.exists()) {
                    break;
                }
                throw new IllegalArgumentException("Reserved lifecycle metadata path already belongs to the archive");
            case 3:
                n6 n6Var7 = nbVar2.f4424d;
                String str84 = nbVar2.f4423c;
                q7 q7Var16 = nbVar2.f4422b;
                ob obVar7 = nbVar2.f4421a;
                n5.y(obj);
                str = "Required value was null.";
                n6Var = n6Var6;
                z6Var = z6Var;
                q7Var3 = q7Var16;
                hVar8 = hVar8;
                n6Var2 = n6Var7;
                file = file29;
                str2 = "runtimeCompatibilityCertified";
                nbVar = nbVar2;
                str7 = str84;
                obVar2 = obVar7;
                str3 = "normalInstaller";
                strA = we.m.f(mVar4).f().a(q7Var3, obVar2.b(), str7);
                if (strA == null) {
                    throw new sc("UNSUPPORTED", strA);
                }
                if (wf.m.e0(wf.d0.J(cg.f.b(17), cg.f.b(21), cg.f.b(25)), jg.x(obVar2.b(), q7Var3))) {
                    throw new sc("UNSUPPORTED", "Required Java runtime is not available.");
                }
                file3 = new File(file.getParentFile(), "prepared-server");
                if (!file3.exists()) {
                    throw new IllegalArgumentException("Failed requirement.");
                }
                if (file3.mkdirs()) {
                    throw new IllegalStateException("Check failed.");
                }
                ag.h context4 = nbVar.getContext();
                d dVar5 = d.f3458f;
                sb sbVarI4 = d.i(file, obVar2, nbVar.Q, new z3(9, context4));
                Object obj14 = o5.f4487a;
                q7 q7VarF4 = o5.f(q7Var3, obVar2.b(), str7);
                str8 = str7;
                ag.c cVar4 = null;
                lb lbVar7 = new lb(mVar4, cVar4, 0);
                nb nbVar6 = nbVar;
                File file3110 = file;
                str9 = "Check failed.";
                af.k2 k2Var4 = new af.k2(mVar4, file3110, q7VarF4, cVar4, 18);
                lb lbVar8 = new lb(mVar4, cVar4, 1);
                nbVar6.f4421a = obVar2;
                nbVar6.f4422b = q7Var3;
                nbVar6.f4423c = str8;
                nbVar6.f4424d = n6Var2;
                nbVar6.f4425e = file3;
                nbVar6.f4426f = context4;
                nbVar6.L = 4;
                mVar = mVar4;
                n6Var3 = n6Var2;
                file4 = file3110;
                hVar = context4;
                obVar3 = obVar2;
                q7Var4 = q7Var3;
                objP0 = dVar5.p0(sbVarI4, obVar3, nbVar6.Q, q7Var4, lbVar7, k2Var4, lbVar8, nbVar6);
                nbVar2 = nbVar6;
                if (objP0 != aVar5) {
                    str10 = str8;
                    file5 = file3;
                    n6Var4 = n6Var3;
                    tbVar = (tb) objP0;
                    wbVar = tbVar.f4926a;
                    listA = tbVar.a();
                    usableSpace = file5.getUsableSpace();
                    arrayList = (ArrayList) listA;
                    size = arrayList.size();
                    jB = 0;
                    i4 = 0;
                    while (i4 < size) {
                        Object obj15 = arrayList.get(i4);
                        i4++;
                        jB = ((jb) obj15).b() + jB;
                    }
                    if (usableSpace < jB + 536870912) {
                        throw new sc("INSUFFICIENT_STORAGE", "Not enough space for server files and loader reserve.");
                    }
                    File file3111 = file5;
                    q7Var5 = q7Var4;
                    file6 = file3111;
                    tbVar2 = tbVar;
                    wbVar2 = wbVar;
                    list = listA;
                    file7 = file4;
                    str11 = str2;
                    hVar2 = hVar;
                    hVar3 = hVar8;
                    i10 = 0;
                    obVar4 = obVar3;
                    it = arrayList.iterator();
                    str12 = str3;
                    i11 = 0;
                    str13 = str10;
                    mVar2 = mVar;
                    while (it.hasNext()) {
                        next = it.next();
                        aVar = aVar5;
                        i12 = i11 + 1;
                        if (i11 < 0) {
                            th.N();
                            throw null;
                        }
                        jb jbVar3 = (jb) next;
                        ug.e0.o(nbVar2.getContext());
                        File fileT3 = sj.t(file6, jbVar3.c());
                        z6 z6Var4 = (z6) mVar2.f35031a;
                        kb kbVar3 = new kb(hVar3, i11, list, null);
                        nbVar2.f4421a = obVar4;
                        nbVar2.f4422b = q7Var5;
                        nbVar2.f4423c = str13;
                        nbVar2.f4424d = n6Var4;
                        nbVar2.f4425e = file6;
                        nbVar2.f4426f = hVar2;
                        nbVar2.C = tbVar2;
                        nbVar2.D = wbVar2;
                        nbVar2.E = list;
                        nbVar2.F = mVar2;
                        nbVar2.G = hVar3;
                        nbVar2.H = it;
                        i10 = i10;
                        nbVar2.I = i10;
                        i11 = i12;
                        nbVar2.J = i11;
                        list2 = list;
                        nbVar2.L = 5;
                        mVar3 = mVar2;
                        it2 = it;
                        objE = z6Var4.e(jbVar3, fileT3, kbVar3, nbVar2);
                        aVar5 = aVar;
                        if (objE == aVar5) {
                            mVar2 = mVar3;
                            list = list2;
                            it = it2;
                        }
                    }
                    tcVar = tc.D;
                    lC = cg.f.c(0L);
                    lC2 = cg.f.c(0L);
                    nbVar2.f4421a = obVar4;
                    nbVar2.f4422b = q7Var5;
                    nbVar2.f4423c = str13;
                    nbVar2.f4424d = n6Var4;
                    nbVar2.f4425e = file6;
                    nbVar2.f4426f = hVar2;
                    nbVar2.C = tbVar2;
                    nbVar2.D = wbVar2;
                    nbVar2.E = null;
                    nbVar2.F = null;
                    nbVar2.G = null;
                    nbVar2.H = null;
                    nbVar2.L = 6;
                    hVar4 = hVar2;
                    file8 = file6;
                    if (nbVar2.M.a(tcVar, lC, lC2, "Applying server configuration…", nbVar2) == aVar5) {
                        q7Var6 = q7Var5;
                        str14 = str13;
                        tbVar3 = tbVar2;
                        file9 = file7;
                        sj.n(file9, file8, tbVar3.c(), new z3(10, hVar4));
                        strB = obVar4.b();
                        numX = jg.x(obVar4.b(), q7Var6);
                        if (numX != null) {
                            throw new IllegalArgumentException(str);
                        }
                        q7Var7 = q7Var6;
                        listA2 = ig.f3992a.a(file8, strB, q7Var7, str14, numX.intValue());
                        zIsEmpty = listA2.isEmpty();
                        str15 = "otherEntryPayloadsUnchanged";
                        str16 = "changedAnnotations";
                        str17 = "bytecodeChanged";
                        str18 = "resultSha256";
                        str19 = "originalSha256";
                        str20 = "originalBackup";
                        wb wbVar5 = wbVar2;
                        str21 = "recipe";
                        if (zIsEmpty) {
                            wf wfVar15 = (wf) wf.m.E0(listA2);
                            File file3112 = new File(file8, "mchost-datapack-validator-compatibility.json");
                            str22 = str12;
                            str23 = str11;
                            String string113 = new JSONObject().put(str22, true).put(str23, false).put("symlinkValidationPreserved", true).put("recipe", wfVar15.f()).put("originalSha256", wfVar15.d()).put("resultSha256", wfVar15.g()).put("originalBackup", wfVar15.c()).put("bytecodeChanged", true).put("changedAnnotations", 0).put("otherEntryPayloadsUnchanged", wfVar15.e()).put("ownBridgeSha256", "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f").toString();
                            str24 = str72;
                            kotlin.jvm.internal.m.e(string113, str24);
                            hg.l.H(file3112, string113);
                        } else {
                            str22 = str12;
                            str23 = str11;
                            str24 = str72;
                        }
                        strB2 = obVar4.b();
                        numX2 = jg.x(obVar4.b(), q7Var7);
                        if (numX2 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        listA3 = xh.f5301a.a(file8, strB2, q7Var7, str14, numX2.intValue());
                        file10 = file8;
                        str25 = str14;
                        if (listA3.isEmpty()) {
                            File file3113 = new File(file10, "mchost-waila-client-plugin-compatibility.json");
                            JSONObject jSONObjectPut111 = new JSONObject().put(str22, true).put(str23, false).put("serverGameplayClassesPreserved", true);
                            jSONArray11 = new JSONArray();
                            it8 = listA3.iterator();
                            while (it8.hasNext()) {
                                Iterator it19 = it8;
                                wf wfVar16 = (wf) it8.next();
                                jSONArray11.put(new JSONObject().put("recipe", wfVar16.f()).put("originalSha256", wfVar16.d()).put("resultSha256", wfVar16.g()).put("originalBackup", wfVar16.c()).put("bytecodeChanged", wfVar16.f5212h).put("otherEntryPayloadsUnchanged", wfVar16.e()));
                                str22 = str22;
                                it8 = it19;
                                file10 = file10;
                            }
                            file11 = file10;
                            str26 = str22;
                            String string114 = jSONObjectPut111.put("repairs", jSONArray11).toString();
                            kotlin.jvm.internal.m.e(string114, str24);
                            hg.l.H(file3113, string114);
                        } else {
                            file11 = file10;
                            str26 = str22;
                        }
                        Object obj16 = bh.f3315a;
                        strB3 = obVar4.b();
                        numX3 = jg.x(obVar4.b(), q7Var7);
                        if (numX3 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        file12 = file11;
                        listA4 = bh.a(file12, strB3, q7Var7, str25, numX3.intValue());
                        if (listA4.isEmpty()) {
                            File file3114 = new File(file12, "mchost-mainhttp-bootstrap-compatibility.json");
                            str27 = str26;
                            str29 = str23;
                            JSONObject jSONObjectPut112 = new JSONObject().put(str27, true).put(str29, false).put("realProvidersAndActivationCallbacksPreserved", true);
                            jSONArray10 = new JSONArray();
                            it7 = listA4.iterator();
                            while (it7.hasNext()) {
                                wf wfVar17 = (wf) it7.next();
                                File file3115 = file12;
                                String str717 = str16;
                                jSONArray10.put(new JSONObject().put("recipe", wfVar17.f()).put("originalSha256", wfVar17.d()).put("resultSha256", wfVar17.g()).put("originalBackup", wfVar17.c()).put(str17, true).put(str717, 0).put("otherEntryPayloadsUnchanged", wfVar17.e()));
                                it7 = it7;
                                str17 = str17;
                                str16 = str717;
                                file12 = file3115;
                            }
                            file13 = file12;
                            str28 = str16;
                            str30 = str17;
                            String string27 = jSONObjectPut112.put("repairs", jSONArray10).toString();
                            kotlin.jvm.internal.m.e(string27, str24);
                            hg.l.H(file3114, string27);
                        } else {
                            file13 = file12;
                            str27 = str26;
                            str28 = str16;
                            str29 = str23;
                            str30 = "bytecodeChanged";
                        }
                        strB4 = obVar4.b();
                        numX4 = jg.x(obVar4.b(), q7Var7);
                        if (numX4 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        listA5 = hg.f3908a.a(file13, strB4, q7Var7, str25, numX4.intValue());
                        file14 = file13;
                        str31 = "allAuthorClassesUnchanged";
                        if (listA5.isEmpty()) {
                            File file3116 = new File(file14, "mchost-client-render-mixin-role.json");
                            JSONObject jSONObjectPut113 = new JSONObject().put(str27, true).put(str29, false).put("allAuthorClassesUnchanged", true).put("serverCommonMixinsPreserved", true);
                            jSONArray9 = new JSONArray();
                            it6 = listA5.iterator();
                            while (it6.hasNext()) {
                                Iterator it110 = it6;
                                wf wfVar18 = (wf) it6.next();
                                jSONArray9.put(new JSONObject().put("recipe", wfVar18.f()).put("originalSha256", wfVar18.d()).put("resultSha256", wfVar18.g()).put("originalBackup", wfVar18.c()).put(str30, wfVar18.f5212h).put(str28, wfVar18.f5211g).put("otherEntryPayloadsUnchanged", wfVar18.e()));
                                str27 = str27;
                                it6 = it110;
                                str29 = str29;
                                str31 = str31;
                            }
                            str32 = str31;
                            str33 = str27;
                            str34 = str29;
                            String string28 = jSONObjectPut113.put("repairs", jSONArray9).toString();
                            kotlin.jvm.internal.m.e(string28, str24);
                            hg.l.H(file3116, string28);
                        } else {
                            str32 = "allAuthorClassesUnchanged";
                            str33 = str27;
                            str34 = str29;
                        }
                        hhVar = hh.f3909a;
                        strB5 = obVar4.b();
                        numX5 = jg.x(obVar4.b(), q7Var7);
                        if (numX5 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        listA6 = hhVar.a(file14, strB5, q7Var7, str25, numX5.intValue());
                        kgVar = kg.f4166a;
                        strB6 = obVar4.b();
                        numX6 = jg.x(obVar4.b(), q7Var7);
                        if (numX6 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        arrayListA0 = wf.m.A0(kgVar.a(file14, strB6, q7Var7, str25, numX6.intValue()), listA6);
                        if (arrayListA0.isEmpty()) {
                            jSONArray8 = new JSONArray();
                            size3 = arrayListA0.size();
                            while (i14 < size3) {
                                gh ghVar3 = (gh) arrayListA0.get(i14);
                                jSONArray8.put(new JSONObject().put("recipe", ghVar3.e()).put("originalSha256", ghVar3.c()).put("resultSha256", ghVar3.f()).put("originalBackup", ghVar3.b()).put("changedEntries", new JSONArray((Collection) ghVar3.a())).put("otherEntryPayloadsUnchanged", ghVar3.d()).put("changedClasses", 0).put(str28, 0).put(str30, false).put(str32, true).put("allBiomeTagsUnchanged", true).put("allNestedProvidersUnchanged", true));
                                arrayListA0 = arrayListA0;
                                size3 = size3;
                            }
                            File file3117 = new File(file14, "mchost-passive-forge-data-compatibility.json");
                            str35 = str33;
                            str36 = str34;
                            String string29 = new JSONObject().put(str35, true).put(str36, false).put("repairs", jSONArray8).toString();
                            kotlin.jvm.internal.m.e(string29, str24);
                            hg.l.H(file3117, string29);
                        } else {
                            str35 = str33;
                            str36 = str34;
                        }
                        strB7 = obVar4.b();
                        numX7 = jg.x(obVar4.b(), q7Var7);
                        if (numX7 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        listA7 = fh.f3717a.a(r7, strB7, q7Var7, str25, numX7.intValue());
                        q7Var8 = q7Var7;
                        str37 = str25;
                        if (listA7.isEmpty()) {
                            File file322 = new File(file14, "mchost-neoforge-client-entrypoint-compatibility.json");
                            JSONObject jSONObjectPut114 = new JSONObject().put(str35, true).put(str36, false).put("serverDataAndCodePreserved", true);
                            jSONArray7 = new JSONArray();
                            it5 = listA7.iterator();
                            while (it5.hasNext()) {
                                Iterator it111 = it5;
                                wf wfVar19 = (wf) it5.next();
                                jSONArray7.put(new JSONObject().put("recipe", wfVar19.f()).put("originalSha256", wfVar19.d()).put("resultSha256", wfVar19.g()).put("originalBackup", wfVar19.c()).put(str30, wfVar19.f5212h).put(str28, wfVar19.f5211g).put("otherEntryPayloadsUnchanged", wfVar19.e()));
                                str35 = str35;
                                it5 = it111;
                                str37 = str37;
                            }
                            str38 = str35;
                            str39 = str37;
                            String string210 = jSONObjectPut114.put("repairs", jSONArray7).toString();
                            kotlin.jvm.internal.m.e(string210, str24);
                            hg.l.H(file322, string210);
                        } else {
                            str38 = str35;
                            str39 = str37;
                        }
                        strB8 = obVar4.b();
                        numX8 = jg.x(obVar4.b(), q7Var8);
                        if (numX8 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        file15 = file14;
                        str40 = str39;
                        listD = e1.d(file15, strB8, q7Var8, str40, numX8.intValue());
                        if (listD.isEmpty()) {
                            File file323 = new File(file15, "mchost-client-event-subscriber-compatibility.json");
                            String str718 = str38;
                            str42 = str718;
                            str67 = str36;
                            JSONObject jSONObjectPut115 = new JSONObject().put(str718, true).put(str67, false);
                            jSONArray6 = new JSONArray();
                            while (r32.hasNext()) {
                                String str719 = str67;
                                jSONArray6.put(new JSONObject().put("recipe", wfVar6.f()).put("originalSha256", wfVar6.d()).put("resultSha256", wfVar6.g()).put("originalBackup", wfVar6.c()).put(str30, wfVar6.f5212h).put(str28, wfVar6.f5211g).put("otherEntryPayloadsUnchanged", wfVar6.e()));
                                file15 = file15;
                                str40 = str40;
                                str67 = str719;
                            }
                            str36 = str67;
                            file16 = file15;
                            str41 = str40;
                            String string211 = jSONObjectPut115.put("repairs", jSONArray6).toString();
                            kotlin.jvm.internal.m.e(string211, str24);
                            hg.l.H(file323, string211);
                        } else {
                            file16 = file15;
                            str41 = str40;
                            str42 = str38;
                        }
                        strB9 = obVar4.b();
                        numX9 = jg.x(obVar4.b(), q7Var8);
                        if (numX9 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        file17 = file16;
                        str43 = str41;
                        listB = nh.b(file17, strB9, q7Var8, str43, numX9.intValue());
                        if (listB.isEmpty()) {
                            File file4110 = new File(file17, "mchost-scoreboard-lifecycle-compatibility.json");
                            JSONObject jSONObjectPut116 = new JSONObject().put(str42, true).put(str36, false).put("ownBridgeSha256", "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a");
                            jSONArray5 = new JSONArray();
                            it4 = listB.iterator();
                            while (it4.hasNext()) {
                                Iterator it112 = it4;
                                wf wfVar110 = (wf) it4.next();
                                jSONArray5.put(new JSONObject().put("recipe", wfVar110.f()).put("originalSha256", wfVar110.d()).put("resultSha256", wfVar110.g()).put("originalBackup", wfVar110.c()).put(str30, wfVar110.f5212h).put(str28, wfVar110.f5211g).put("otherEntryPayloadsUnchanged", wfVar110.e()));
                                file17 = file17;
                                it4 = it112;
                                str43 = str43;
                            }
                            file18 = file17;
                            str44 = str43;
                            String string212 = jSONObjectPut116.put("repairs", jSONArray5).toString();
                            kotlin.jvm.internal.m.e(string212, str24);
                            hg.l.H(file4110, string212);
                        } else {
                            file18 = file17;
                            str44 = str43;
                        }
                        strB10 = obVar4.b();
                        numX10 = jg.x(obVar4.b(), q7Var8);
                        if (numX10 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        file19 = file18;
                        str45 = str44;
                        listB2 = g1.b(file19, strB10, q7Var8, str45, numX10.intValue());
                        if (listB2.isEmpty()) {
                            jSONArray3 = new JSONArray();
                            while (r32.hasNext()) {
                                String str7110 = str45;
                                q7 q7Var17 = q7Var8;
                                JSONObject jSONObjectPut117 = new JSONObject().put("recipe", wfVar8.f()).put("originalSha256", wfVar8.d()).put(str18, wfVar8.g()).put(str20, wfVar8.c());
                                jSONArray4 = new JSONArray();
                                while (r37.hasNext()) {
                                    jSONArray4.put(new JSONObject().put("classPath", vfVar.a()).put("originalClassSha256", vfVar.b()).put("patchClassSha256", vfVar.c()));
                                    str20 = str20;
                                    str18 = str18;
                                }
                                jSONArray3.put(jSONObjectPut117.put("classPatches", jSONArray4).put("otherEntryPayloadsUnchanged", wfVar8.e()).put("changedMethodAnnotations", 1).put(str30, false).put("serverFireLogicRetained", true).put("wholeMixinMovedOrRemoved", false));
                                q7Var8 = q7Var17;
                                str45 = str7110;
                                str20 = str20;
                                str18 = str18;
                            }
                            str46 = str18;
                            str47 = str20;
                            q7Var9 = q7Var8;
                            str48 = str45;
                            File file4111 = new File(file19, "mchost-client-method-role-compatibility.json");
                            str49 = str42;
                            str50 = str36;
                            String string213 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray3).toString();
                            kotlin.jvm.internal.m.e(string213, str24);
                            hg.l.H(file4111, string213);
                        } else {
                            str46 = "resultSha256";
                            str47 = "originalBackup";
                            q7Var9 = q7Var8;
                            str48 = str45;
                            str49 = str42;
                            str50 = str36;
                        }
                        List list8 = gg.f3814a;
                        strB11 = obVar4.b();
                        q7Var10 = q7Var9;
                        numX11 = jg.x(obVar4.b(), q7Var10);
                        if (numX11 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        str51 = str48;
                        listA8 = gg.a(file19, strB11, q7Var10, str51, numX11.intValue());
                        if (listA8.isEmpty()) {
                            jSONArray = new JSONArray();
                            it3 = listA8.iterator();
                            while (it3.hasNext()) {
                                eg egVar3 = (eg) it3.next();
                                Iterator it113 = it3;
                                String str7111 = str51;
                                String str7112 = str19;
                                JSONObject jSONObjectPut118 = new JSONObject().put(str21, egVar3.j()).put(str19, egVar3.g()).put(str46, egVar3.k()).put(str47, egVar3.e()).put("classPath", egVar3.d()).put("originalClassSha256", egVar3.f()).put("patchClassSha256", egVar3.i()).put(str15, egVar3.h());
                                jSONArray2 = new JSONArray();
                                String str7113 = str15;
                                arrayList2 = (ArrayList) egVar3.c();
                                size2 = arrayList2.size();
                                String str85 = str21;
                                i13 = 0;
                                while (i13 < size2) {
                                    Object obj17 = arrayList2.get(i13);
                                    i13++;
                                    cg cgVar3 = (cg) obj17;
                                    jSONArray2.put(new JSONObject().put("classPath", cgVar3.a()).put("originalClassSha256", cgVar3.b()).put("patchClassSha256", cgVar3.c()));
                                    size2 = size2;
                                    arrayList2 = arrayList2;
                                }
                                jSONArray.put(jSONObjectPut118.put("classPatches", jSONArray2).put(str28, egVar3.b()).put(str30, egVar3.a()));
                                it3 = it113;
                                str19 = str7112;
                                str51 = str7111;
                                str21 = str85;
                                str15 = str7113;
                            }
                            str52 = str19;
                            str53 = str21;
                            str54 = str51;
                            File file4112 = new File(file19, "mchost-common-config-field-compatibility.json");
                            String string115 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray).toString();
                            kotlin.jvm.internal.m.e(string115, str24);
                            hg.l.H(file4112, string115);
                        } else {
                            str52 = "originalSha256";
                            str53 = "recipe";
                            str54 = str51;
                        }
                        strB12 = obVar4.b();
                        numX12 = jg.x(obVar4.b(), q7Var10);
                        if (numX12 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        str55 = str54;
                        rjVarD = sj.d(file19, strB12, q7Var10, str55, numX12.intValue());
                        if (rjVarD != null) {
                            File file4113 = new File(file19, "mchost-stacc-compatibility.json");
                            str57 = str52;
                            str58 = str53;
                            JSONObject jSONObjectPut119 = s.f0.t(str58, "reviewed-stacc-153-original-field-annotation", str57, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f").put(str46, "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649");
                            String strA5 = rjVarD.a();
                            str59 = str47;
                            str56 = "changedClasses";
                            String strK211 = a4.a.k(jSONObjectPut119.put(str59, strA5).put("originalJarCount", rjVarD.b()).put("otherOriginalJarsUnchanged", true).put(str56, 1).put(str28, 1).put(str30, false), str49, true, str50, false);
                            kotlin.jvm.internal.m.e(strK211, str24);
                            hg.l.H(file4113, strK211);
                        } else {
                            str56 = r12;
                            str57 = str52;
                            str58 = str53;
                            str59 = str47;
                        }
                        strB13 = obVar4.b();
                        numX13 = jg.x(obVar4.b(), q7Var10);
                        if (numX13 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        uVarE = v.e(file19, strB13, q7Var10, str55, numX13.intValue());
                        if (uVarE != null) {
                            File file4114 = new File(file19, "mchost-besmirchment-compatibility.json");
                            str61 = str46;
                            str60 = "otherOriginalJarsUnchanged";
                            String string116 = s.f0.t(str58, "author-besmirchment-1201-2-common-annotations", str57, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83").put(str61, "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3").put(str59, uVarE.a()).put("originalJarCount", uVarE.b()).put(str60, true).put(str56, 13).put(str28, 14).put(str30, false).put(str49, true).put("authorCommit", "0160a86e8981736daaa8647ea501d2404d41fadf").put(str50, false).toString();
                            kotlin.jvm.internal.m.e(string116, str24);
                            hg.l.H(file4114, string116);
                        } else {
                            str60 = r1;
                            str61 = str46;
                        }
                        LinkedHashMap linkedHashMap3 = wh.f5216a;
                        strB14 = obVar4.b();
                        numX14 = jg.x(obVar4.b(), q7Var10);
                        if (numX14 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        vhVarA = wh.a(file19, strB14, q7Var10, str55, numX14.intValue());
                        if (vhVarA != null) {
                            File file4115 = new File(file19, "mchost-truncated-directory-recovery.json");
                            JSONObject jSONObjectPut1110 = new JSONObject().put(str58, vhVarA.c()).put(str57, vhVarA.b()).put(str61, vhVarA.d()).put(str59, vhVarA.a()).put("allEntryPayloadsUnchanged", true).put(str30, false).put(str60, true);
                            str62 = str49;
                            String strK212 = a4.a.k(jSONObjectPut1110, str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK212, str24);
                            hg.l.H(file4115, strK212);
                        } else {
                            str62 = str49;
                        }
                        List list9 = o3.f4484a;
                        strB15 = obVar4.b();
                        numX15 = jg.x(obVar4.b(), q7Var10);
                        if (numX15 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        m3VarA = o3.a(file19, strB15, q7Var10, str55, numX15.intValue());
                        if (m3VarA != null) {
                            File file4116 = new File(file9.getParentFile(), "dedicated-server-compatibility.json");
                            str63 = "originalJarCount";
                            String strK213 = a4.a.k(new JSONObject().put(str58, m3VarA.d()).put("originalModSha512", m3VarA.c()).put("bridgeSha256", m3VarA.a()).put(str63, m3VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK213, str24);
                            hg.l.H(file4116, strK213);
                        } else {
                            str63 = r2;
                        }
                        strB16 = obVar4.b();
                        numX16 = jg.x(obVar4.b(), q7Var10);
                        if (numX16 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        b1VarB = c1.b(file19, strB16, q7Var10, str55, numX16.intValue());
                        if (b1VarB != null) {
                            File file4117 = new File(file9.getParentFile(), "completeconfig-server-field-compatibility.json");
                            String strK36 = a4.a.k(s.f0.t(str58, "reviewed-completeconfig-250-server-checkbox-field", "bridgeSha256", "48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8").put(str63, b1VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK36, str24);
                            hg.l.H(file4117, strK36);
                        }
                        strB17 = obVar4.b();
                        numX17 = jg.x(obVar4.b(), q7Var10);
                        if (numX17 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        hiVarC = ii.c(file19, strB17, q7Var10, str55, numX17.intValue());
                        if (hiVarC != null) {
                            File file4118 = new File(file9.getParentFile(), "reviewed-ryo-023-unreachable-client-signatures.json");
                            String strK37 = a4.a.k(s.f0.t(str58, "reviewed-ryo-023-unreachable-client-signatures", "bridgeSha256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f").put(str63, hiVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK37, str24);
                            hg.l.H(file4118, strK37);
                        }
                        strB18 = obVar4.b();
                        numX18 = jg.x(obVar4.b(), q7Var10);
                        if (numX18 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        k3VarH = l3.h(file19, strB18, q7Var10, str55, numX18.intValue());
                        if (k3VarH != null) {
                            File file4119 = new File(file9.getParentFile(), "reviewed-dh-221-forge-server-listeners.json");
                            String strK38 = a4.a.k(s.f0.t(str58, "reviewed-dh-221-forge-server-listeners", "bridgeSha256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd").put(str63, k3VarH.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK38, str24);
                            hg.l.H(file4119, strK38);
                        }
                        strB19 = obVar4.b();
                        numX19 = jg.x(obVar4.b(), q7Var10);
                        if (numX19 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        i3VarC = j3.c(file19, strB19, q7Var10, str55, numX19.intValue());
                        if (i3VarC != null) {
                            file25 = new File(file19, "mchost-dh210-compatibility.json");
                            if (file25.createNewFile()) {
                                throw new IllegalStateException(str9);
                            }
                            String strK39 = a4.a.k(s.f0.t(str58, "reviewed-dh-210-forge-server-listeners", "bridgeSha256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a").put(str63, i3VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK39, str24);
                            hg.l.H(file25, strK39);
                        }
                        str64 = str9;
                        strB20 = obVar4.b();
                        numX20 = jg.x(obVar4.b(), q7Var10);
                        if (numX20 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        e0VarE = f0.e(file19, strB20, q7Var10, str55, numX20.intValue());
                        if (e0VarE != null) {
                            File file5110 = new File(file9.getParentFile(), "cbc-server-visual-compatibility.json");
                            String strK310 = a4.a.k(s.f0.t(str58, "reviewed-cbc-510-server-visual-linkage", "bridgeSha256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab").put(str63, e0VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK310, str24);
                            hg.l.H(file5110, strK310);
                        }
                        strB21 = obVar4.b();
                        numX21 = jg.x(obVar4.b(), q7Var10);
                        if (numX21 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        m5VarC = n5.c(file19, strB21, q7Var10, str55, numX21.intValue());
                        if (m5VarC != null) {
                            File file5111 = new File(file9.getParentFile(), "lan-client-methods-compatibility.json");
                            String strK311 = a4.a.k(s.f0.t(str58, "reviewed-lan-176-client-method-linkage", "bridgeSha256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa").put(str63, m5VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK311, str24);
                            hg.l.H(file5111, strK311);
                        }
                        strB22 = obVar4.b();
                        numX22 = jg.x(obVar4.b(), q7Var10);
                        if (numX22 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        z4VarG = a5.g(file19, strB22, q7Var10, str55, numX22.intValue());
                        if (z4VarG != null) {
                            File file5112 = new File(file9.getParentFile(), "forge-lan-client-methods-compatibility.json");
                            String strK1110 = a4.a.k(s.f0.t(str58, "reviewed-forge-lan-176-client-method-linkage", "bridgeSha256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f").put(str63, z4VarG.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1110, str24);
                            hg.l.H(file5112, strK1110);
                        }
                        strB23 = obVar4.b();
                        numX23 = jg.x(obVar4.b(), q7Var10);
                        if (numX23 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        mjVarB = nj.b(file19, strB23, q7Var10, str55, numX23.intValue());
                        if (mjVarB != null) {
                            File file5113 = new File(file9.getParentFile(), "skeletal-server-render-compatibility.json");
                            String strK1111 = a4.a.k(s.f0.t(str58, "reviewed-skeletal-133-server-render-role", "bridgeSha256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe").put(str63, mjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1111, str24);
                            hg.l.H(file5113, strK1111);
                        }
                        strB24 = obVar4.b();
                        numX24 = jg.x(obVar4.b(), q7Var10);
                        if (numX24 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        w5VarA = x5.a(file19, strB24, q7Var10, str55, numX24.intValue());
                        if (w5VarA != null) {
                            file24 = new File(file19, "mchost-minemenu-keys-compatibility.json");
                            if (file24.createNewFile()) {
                                throw new IllegalStateException(str64);
                            }
                            String strK1112 = a4.a.k(s.f0.t(str58, "reviewed-minemenu-1123-client-key-reflection", "bridgeSha256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d").put(str63, w5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1112, str24);
                            hg.l.H(file24, strK1112);
                        }
                        strB25 = obVar4.b();
                        numX25 = jg.x(obVar4.b(), q7Var10);
                        if (numX25 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        ocVarC = pc.c(file19, strB25, q7Var10, str55, numX25.intValue());
                        if (ocVarC != null) {
                            file23 = new File(file19, "mchost-original-armor-contract.json");
                            if (file23.createNewFile()) {
                                throw new IllegalStateException(str64);
                            }
                            String strK1113 = a4.a.k(s.f0.t(str58, "reviewed-original-armor-name-contract", "bridgeSha256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb").put(str63, ocVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1113, str24);
                            hg.l.H(file23, strK1113);
                        }
                        strB26 = obVar4.b();
                        numX26 = jg.x(obVar4.b(), q7Var10);
                        if (numX26 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        qcVarE = rc.e(file19, strB26, q7Var10, str55, numX26.intValue());
                        if (qcVarE != null) {
                            file22 = new File(file19, "mchost-original-service-discovery.json");
                            if (file22.createNewFile()) {
                                throw new IllegalStateException(str64);
                            }
                            String strK1114 = a4.a.k(s.f0.t(str58, "reviewed-original-service-loader-choice", "bridgeSha256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da").put(str63, qcVarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1114, str24);
                            hg.l.H(file22, strK1114);
                        }
                        strB27 = obVar4.b();
                        numX27 = jg.x(obVar4.b(), q7Var10);
                        if (numX27 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        f1VarA = g1.a(file19, strB27, q7Var10, str55, numX27.intValue());
                        if (f1VarA != null) {
                            file21 = new File(file19, "mchost-core38-watcher-lifecycle.json");
                            if (file21.createNewFile()) {
                                throw new IllegalStateException(str64);
                            }
                            String strK1115 = a4.a.k(s.f0.t(str58, "reviewed-core38-watcher-121-shutdown", "bridgeSha256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c").put(str63, f1VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1115, str24);
                            hg.l.H(file21, strK1115);
                        }
                        strB28 = obVar4.b();
                        numX28 = jg.x(obVar4.b(), q7Var10);
                        if (numX28 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        d1VarC = e1.c(file19, strB28, q7Var10, str55, numX28.intValue());
                        if (d1VarC != null) {
                            File file5114 = new File(file9.getParentFile(), "skeleton-server-config-directory-compatibility.json");
                            String strK1116 = a4.a.k(s.f0.t(str58, "reviewed-skeleton-101-server-config-directory", "bridgeSha256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a").put(str63, d1VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1116, str24);
                            hg.l.H(file5114, strK1116);
                        }
                        strB29 = obVar4.b();
                        numX29 = jg.x(obVar4.b(), q7Var10);
                        if (numX29 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        s5VarB = t5.b(file19, strB29, q7Var10, str55, numX29.intValue());
                        if (s5VarB != null) {
                            File file5115 = new File(file9.getParentFile(), "mana-optional-integration-compatibility.json");
                            String strK1117 = a4.a.k(s.f0.t(str58, "reviewed-mana-103-optional-provider-presence", "bridgeSha256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3").put(str63, s5VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1117, str24);
                            hg.l.H(file5115, strK1117);
                        }
                        strB30 = obVar4.b();
                        numX30 = jg.x(obVar4.b(), q7Var10);
                        if (numX30 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        i5VarE = j5.e(file19, strB30, q7Var10, str55, numX30.intValue());
                        if (i5VarE != null) {
                            File file5116 = new File(file9.getParentFile(), "jamlib-server-menu-compatibility.json");
                            String strK1118 = a4.a.k(s.f0.t(str58, "reviewed-jamlib-107-server-menu-linkage", "bridgeSha256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594").put(str63, i5VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1118, str24);
                            hg.l.H(file5116, strK1118);
                        }
                        strB31 = obVar4.b();
                        numX31 = jg.x(obVar4.b(), q7Var10);
                        if (numX31 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        gjVarB = hj.b(file19, strB31, q7Var10, str55, numX31.intValue());
                        if (gjVarB != null) {
                            File file5117 = new File(file9.getParentFile(), "server-player-selector-compatibility.json");
                            String strK1119 = a4.a.k(s.f0.t(str58, "reviewed-server-player-selector153", "bridgeSha256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784").put(str63, gjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK1119, str24);
                            hg.l.H(file5117, strK1119);
                        }
                        Object obj18 = mc.f4330a;
                        strB32 = obVar4.b();
                        numX32 = jg.x(obVar4.b(), q7Var10);
                        if (numX32 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        lcVarA = mc.a(file19, strB32, q7Var10, str55, numX32.intValue());
                        if (lcVarA != null) {
                            File file5118 = new File(file9.getParentFile(), "optional-datapack-condition-compatibility.json");
                            str65 = str59;
                            String string117 = s.f0.t(str58, "reviewed-optional-apotheosis-module-conditions", str57, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32").put(str61, lcVarA.c()).put("changedResources", lcVarA.a()).put("otherEntriesUnchanged", true).put(str65, lcVarA.b()).put(str62, true).put(str50, false).toString();
                            kotlin.jvm.internal.m.e(string117, str24);
                            hg.l.H(file5118, string117);
                        } else {
                            str65 = str59;
                        }
                        Set set6 = n0.f4367a;
                        strB33 = obVar4.b();
                        numX33 = jg.x(obVar4.b(), q7Var10);
                        if (numX33 != null) {
                            throw new IllegalArgumentException(str);
                        }
                        m0VarA = n0.a(file19, strB33, q7Var10, str55, numX33.intValue());
                        if (m0VarA != null) {
                            File file5119 = new File(file9.getParentFile(), "chunk-request-compatibility.json");
                            String strK214 = a4.a.k(new JSONObject().put(str58, m0VarA.c()).put("bridgeSha256", m0VarA.a()).put(str63, m0VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                            kotlin.jvm.internal.m.e(strK214, str24);
                            hg.l.H(file5119, strK214);
                        }
                        file20 = new File(file19, "mchost-lifecycle-compatibility.json");
                        if (file20.exists()) {
                            break;
                        }
                        throw new IllegalArgumentException("Reserved lifecycle metadata path already belongs to the archive");
                    }
                }
                return aVar5;
            case 4:
                ag.h hVar9 = nbVar2.f4426f;
                file5 = nbVar2.f4425e;
                n6Var4 = nbVar2.f4424d;
                String str86 = nbVar2.f4423c;
                q7 q7Var18 = nbVar2.f4422b;
                ob obVar8 = nbVar2.f4421a;
                n5.y(obj);
                str = "Required value was null.";
                z6Var = z6Var;
                hVar8 = hVar8;
                str9 = "Check failed.";
                hVar = hVar9;
                q7Var4 = q7Var18;
                file4 = file29;
                str2 = "runtimeCompatibilityCertified";
                mVar = mVar4;
                n6Var = n6Var6;
                str10 = str86;
                str3 = "normalInstaller";
                obVar3 = obVar8;
                objP0 = obj;
                tbVar = (tb) objP0;
                wbVar = tbVar.f4926a;
                listA = tbVar.a();
                usableSpace = file5.getUsableSpace();
                arrayList = (ArrayList) listA;
                size = arrayList.size();
                jB = 0;
                i4 = 0;
                while (i4 < size) {
                    Object obj19 = arrayList.get(i4);
                    i4++;
                    jB = ((jb) obj19).b() + jB;
                }
                if (usableSpace < jB + 536870912) {
                    throw new sc("INSUFFICIENT_STORAGE", "Not enough space for server files and loader reserve.");
                }
                File file3118 = file5;
                q7Var5 = q7Var4;
                file6 = file3118;
                tbVar2 = tbVar;
                wbVar2 = wbVar;
                list = listA;
                file7 = file4;
                str11 = str2;
                hVar2 = hVar;
                hVar3 = hVar8;
                i10 = 0;
                obVar4 = obVar3;
                it = arrayList.iterator();
                str12 = str3;
                i11 = 0;
                str13 = str10;
                mVar2 = mVar;
                while (it.hasNext()) {
                    next = it.next();
                    aVar = aVar5;
                    i12 = i11 + 1;
                    if (i11 < 0) {
                        th.N();
                        throw null;
                    }
                    jb jbVar4 = (jb) next;
                    ug.e0.o(nbVar2.getContext());
                    File fileT4 = sj.t(file6, jbVar4.c());
                    z6 z6Var5 = (z6) mVar2.f35031a;
                    kb kbVar4 = new kb(hVar3, i11, list, null);
                    nbVar2.f4421a = obVar4;
                    nbVar2.f4422b = q7Var5;
                    nbVar2.f4423c = str13;
                    nbVar2.f4424d = n6Var4;
                    nbVar2.f4425e = file6;
                    nbVar2.f4426f = hVar2;
                    nbVar2.C = tbVar2;
                    nbVar2.D = wbVar2;
                    nbVar2.E = list;
                    nbVar2.F = mVar2;
                    nbVar2.G = hVar3;
                    nbVar2.H = it;
                    i10 = i10;
                    nbVar2.I = i10;
                    i11 = i12;
                    nbVar2.J = i11;
                    list2 = list;
                    nbVar2.L = 5;
                    mVar3 = mVar2;
                    it2 = it;
                    objE = z6Var5.e(jbVar4, fileT4, kbVar4, nbVar2);
                    aVar5 = aVar;
                    if (objE == aVar5) {
                        return aVar5;
                    }
                    mVar2 = mVar3;
                    list = list2;
                    it = it2;
                }
                tcVar = tc.D;
                lC = cg.f.c(0L);
                lC2 = cg.f.c(0L);
                nbVar2.f4421a = obVar4;
                nbVar2.f4422b = q7Var5;
                nbVar2.f4423c = str13;
                nbVar2.f4424d = n6Var4;
                nbVar2.f4425e = file6;
                nbVar2.f4426f = hVar2;
                nbVar2.C = tbVar2;
                nbVar2.D = wbVar2;
                nbVar2.E = null;
                nbVar2.F = null;
                nbVar2.G = null;
                nbVar2.H = null;
                nbVar2.L = 6;
                hVar4 = hVar2;
                file8 = file6;
                if (nbVar2.M.a(tcVar, lC, lC2, "Applying server configuration…", nbVar2) == aVar5) {
                    return aVar5;
                }
                q7Var6 = q7Var5;
                str14 = str13;
                tbVar3 = tbVar2;
                file9 = file7;
                sj.n(file9, file8, tbVar3.c(), new z3(10, hVar4));
                strB = obVar4.b();
                numX = jg.x(obVar4.b(), q7Var6);
                if (numX != null) {
                    throw new IllegalArgumentException(str);
                }
                q7Var7 = q7Var6;
                listA2 = ig.f3992a.a(file8, strB, q7Var7, str14, numX.intValue());
                zIsEmpty = listA2.isEmpty();
                str15 = "otherEntryPayloadsUnchanged";
                str16 = "changedAnnotations";
                str17 = "bytecodeChanged";
                str18 = "resultSha256";
                str19 = "originalSha256";
                str20 = "originalBackup";
                wb wbVar6 = wbVar2;
                str21 = "recipe";
                if (zIsEmpty) {
                    wf wfVar111 = (wf) wf.m.E0(listA2);
                    File file3119 = new File(file8, "mchost-datapack-validator-compatibility.json");
                    str22 = str12;
                    str23 = str11;
                    String string118 = new JSONObject().put(str22, true).put(str23, false).put("symlinkValidationPreserved", true).put("recipe", wfVar111.f()).put("originalSha256", wfVar111.d()).put("resultSha256", wfVar111.g()).put("originalBackup", wfVar111.c()).put("bytecodeChanged", true).put("changedAnnotations", 0).put("otherEntryPayloadsUnchanged", wfVar111.e()).put("ownBridgeSha256", "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f").toString();
                    str24 = str72;
                    kotlin.jvm.internal.m.e(string118, str24);
                    hg.l.H(file3119, string118);
                } else {
                    str22 = str12;
                    str23 = str11;
                    str24 = str72;
                }
                strB2 = obVar4.b();
                numX2 = jg.x(obVar4.b(), q7Var7);
                if (numX2 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA3 = xh.f5301a.a(file8, strB2, q7Var7, str14, numX2.intValue());
                file10 = file8;
                str25 = str14;
                if (listA3.isEmpty()) {
                    File file31110 = new File(file10, "mchost-waila-client-plugin-compatibility.json");
                    JSONObject jSONObjectPut1111 = new JSONObject().put(str22, true).put(str23, false).put("serverGameplayClassesPreserved", true);
                    jSONArray11 = new JSONArray();
                    it8 = listA3.iterator();
                    while (it8.hasNext()) {
                        Iterator it114 = it8;
                        wf wfVar112 = (wf) it8.next();
                        jSONArray11.put(new JSONObject().put("recipe", wfVar112.f()).put("originalSha256", wfVar112.d()).put("resultSha256", wfVar112.g()).put("originalBackup", wfVar112.c()).put("bytecodeChanged", wfVar112.f5212h).put("otherEntryPayloadsUnchanged", wfVar112.e()));
                        str22 = str22;
                        it8 = it114;
                        file10 = file10;
                    }
                    file11 = file10;
                    str26 = str22;
                    String string119 = jSONObjectPut1111.put("repairs", jSONArray11).toString();
                    kotlin.jvm.internal.m.e(string119, str24);
                    hg.l.H(file31110, string119);
                } else {
                    file11 = file10;
                    str26 = str22;
                }
                Object obj110 = bh.f3315a;
                strB3 = obVar4.b();
                numX3 = jg.x(obVar4.b(), q7Var7);
                if (numX3 != null) {
                    throw new IllegalArgumentException(str);
                }
                file12 = file11;
                listA4 = bh.a(file12, strB3, q7Var7, str25, numX3.intValue());
                if (listA4.isEmpty()) {
                    File file31111 = new File(file12, "mchost-mainhttp-bootstrap-compatibility.json");
                    str27 = str26;
                    str29 = str23;
                    JSONObject jSONObjectPut1112 = new JSONObject().put(str27, true).put(str29, false).put("realProvidersAndActivationCallbacksPreserved", true);
                    jSONArray10 = new JSONArray();
                    it7 = listA4.iterator();
                    while (it7.hasNext()) {
                        wf wfVar113 = (wf) it7.next();
                        File file31112 = file12;
                        String str7114 = str16;
                        jSONArray10.put(new JSONObject().put("recipe", wfVar113.f()).put("originalSha256", wfVar113.d()).put("resultSha256", wfVar113.g()).put("originalBackup", wfVar113.c()).put(str17, true).put(str7114, 0).put("otherEntryPayloadsUnchanged", wfVar113.e()));
                        it7 = it7;
                        str17 = str17;
                        str16 = str7114;
                        file12 = file31112;
                    }
                    file13 = file12;
                    str28 = str16;
                    str30 = str17;
                    String string214 = jSONObjectPut1112.put("repairs", jSONArray10).toString();
                    kotlin.jvm.internal.m.e(string214, str24);
                    hg.l.H(file31111, string214);
                } else {
                    file13 = file12;
                    str27 = str26;
                    str28 = str16;
                    str29 = str23;
                    str30 = "bytecodeChanged";
                }
                strB4 = obVar4.b();
                numX4 = jg.x(obVar4.b(), q7Var7);
                if (numX4 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA5 = hg.f3908a.a(file13, strB4, q7Var7, str25, numX4.intValue());
                file14 = file13;
                str31 = "allAuthorClassesUnchanged";
                if (listA5.isEmpty()) {
                    File file31113 = new File(file14, "mchost-client-render-mixin-role.json");
                    JSONObject jSONObjectPut1113 = new JSONObject().put(str27, true).put(str29, false).put("allAuthorClassesUnchanged", true).put("serverCommonMixinsPreserved", true);
                    jSONArray9 = new JSONArray();
                    it6 = listA5.iterator();
                    while (it6.hasNext()) {
                        Iterator it115 = it6;
                        wf wfVar114 = (wf) it6.next();
                        jSONArray9.put(new JSONObject().put("recipe", wfVar114.f()).put("originalSha256", wfVar114.d()).put("resultSha256", wfVar114.g()).put("originalBackup", wfVar114.c()).put(str30, wfVar114.f5212h).put(str28, wfVar114.f5211g).put("otherEntryPayloadsUnchanged", wfVar114.e()));
                        str27 = str27;
                        it6 = it115;
                        str29 = str29;
                        str31 = str31;
                    }
                    str32 = str31;
                    str33 = str27;
                    str34 = str29;
                    String string215 = jSONObjectPut1113.put("repairs", jSONArray9).toString();
                    kotlin.jvm.internal.m.e(string215, str24);
                    hg.l.H(file31113, string215);
                } else {
                    str32 = "allAuthorClassesUnchanged";
                    str33 = str27;
                    str34 = str29;
                }
                hhVar = hh.f3909a;
                strB5 = obVar4.b();
                numX5 = jg.x(obVar4.b(), q7Var7);
                if (numX5 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA6 = hhVar.a(file14, strB5, q7Var7, str25, numX5.intValue());
                kgVar = kg.f4166a;
                strB6 = obVar4.b();
                numX6 = jg.x(obVar4.b(), q7Var7);
                if (numX6 != null) {
                    throw new IllegalArgumentException(str);
                }
                arrayListA0 = wf.m.A0(kgVar.a(file14, strB6, q7Var7, str25, numX6.intValue()), listA6);
                if (arrayListA0.isEmpty()) {
                    jSONArray8 = new JSONArray();
                    size3 = arrayListA0.size();
                    while (i14 < size3) {
                        gh ghVar4 = (gh) arrayListA0.get(i14);
                        jSONArray8.put(new JSONObject().put("recipe", ghVar4.e()).put("originalSha256", ghVar4.c()).put("resultSha256", ghVar4.f()).put("originalBackup", ghVar4.b()).put("changedEntries", new JSONArray((Collection) ghVar4.a())).put("otherEntryPayloadsUnchanged", ghVar4.d()).put("changedClasses", 0).put(str28, 0).put(str30, false).put(str32, true).put("allBiomeTagsUnchanged", true).put("allNestedProvidersUnchanged", true));
                        arrayListA0 = arrayListA0;
                        size3 = size3;
                    }
                    File file31114 = new File(file14, "mchost-passive-forge-data-compatibility.json");
                    str35 = str33;
                    str36 = str34;
                    String string216 = new JSONObject().put(str35, true).put(str36, false).put("repairs", jSONArray8).toString();
                    kotlin.jvm.internal.m.e(string216, str24);
                    hg.l.H(file31114, string216);
                } else {
                    str35 = str33;
                    str36 = str34;
                }
                strB7 = obVar4.b();
                numX7 = jg.x(obVar4.b(), q7Var7);
                if (numX7 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA7 = fh.f3717a.a(r7, strB7, q7Var7, str25, numX7.intValue());
                q7Var8 = q7Var7;
                str37 = str25;
                if (listA7.isEmpty()) {
                    File file324 = new File(file14, "mchost-neoforge-client-entrypoint-compatibility.json");
                    JSONObject jSONObjectPut1114 = new JSONObject().put(str35, true).put(str36, false).put("serverDataAndCodePreserved", true);
                    jSONArray7 = new JSONArray();
                    it5 = listA7.iterator();
                    while (it5.hasNext()) {
                        Iterator it116 = it5;
                        wf wfVar115 = (wf) it5.next();
                        jSONArray7.put(new JSONObject().put("recipe", wfVar115.f()).put("originalSha256", wfVar115.d()).put("resultSha256", wfVar115.g()).put("originalBackup", wfVar115.c()).put(str30, wfVar115.f5212h).put(str28, wfVar115.f5211g).put("otherEntryPayloadsUnchanged", wfVar115.e()));
                        str35 = str35;
                        it5 = it116;
                        str37 = str37;
                    }
                    str38 = str35;
                    str39 = str37;
                    String string217 = jSONObjectPut1114.put("repairs", jSONArray7).toString();
                    kotlin.jvm.internal.m.e(string217, str24);
                    hg.l.H(file324, string217);
                } else {
                    str38 = str35;
                    str39 = str37;
                }
                strB8 = obVar4.b();
                numX8 = jg.x(obVar4.b(), q7Var8);
                if (numX8 != null) {
                    throw new IllegalArgumentException(str);
                }
                file15 = file14;
                str40 = str39;
                listD = e1.d(file15, strB8, q7Var8, str40, numX8.intValue());
                if (listD.isEmpty()) {
                    File file325 = new File(file15, "mchost-client-event-subscriber-compatibility.json");
                    String str7115 = str38;
                    str42 = str7115;
                    str67 = str36;
                    JSONObject jSONObjectPut1115 = new JSONObject().put(str7115, true).put(str67, false);
                    jSONArray6 = new JSONArray();
                    while (r32.hasNext()) {
                        String str7116 = str67;
                        jSONArray6.put(new JSONObject().put("recipe", wfVar6.f()).put("originalSha256", wfVar6.d()).put("resultSha256", wfVar6.g()).put("originalBackup", wfVar6.c()).put(str30, wfVar6.f5212h).put(str28, wfVar6.f5211g).put("otherEntryPayloadsUnchanged", wfVar6.e()));
                        file15 = file15;
                        str40 = str40;
                        str67 = str7116;
                    }
                    str36 = str67;
                    file16 = file15;
                    str41 = str40;
                    String string218 = jSONObjectPut1115.put("repairs", jSONArray6).toString();
                    kotlin.jvm.internal.m.e(string218, str24);
                    hg.l.H(file325, string218);
                } else {
                    file16 = file15;
                    str41 = str40;
                    str42 = str38;
                }
                strB9 = obVar4.b();
                numX9 = jg.x(obVar4.b(), q7Var8);
                if (numX9 != null) {
                    throw new IllegalArgumentException(str);
                }
                file17 = file16;
                str43 = str41;
                listB = nh.b(file17, strB9, q7Var8, str43, numX9.intValue());
                if (listB.isEmpty()) {
                    File file41110 = new File(file17, "mchost-scoreboard-lifecycle-compatibility.json");
                    JSONObject jSONObjectPut1116 = new JSONObject().put(str42, true).put(str36, false).put("ownBridgeSha256", "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a");
                    jSONArray5 = new JSONArray();
                    it4 = listB.iterator();
                    while (it4.hasNext()) {
                        Iterator it117 = it4;
                        wf wfVar116 = (wf) it4.next();
                        jSONArray5.put(new JSONObject().put("recipe", wfVar116.f()).put("originalSha256", wfVar116.d()).put("resultSha256", wfVar116.g()).put("originalBackup", wfVar116.c()).put(str30, wfVar116.f5212h).put(str28, wfVar116.f5211g).put("otherEntryPayloadsUnchanged", wfVar116.e()));
                        file17 = file17;
                        it4 = it117;
                        str43 = str43;
                    }
                    file18 = file17;
                    str44 = str43;
                    String string219 = jSONObjectPut1116.put("repairs", jSONArray5).toString();
                    kotlin.jvm.internal.m.e(string219, str24);
                    hg.l.H(file41110, string219);
                } else {
                    file18 = file17;
                    str44 = str43;
                }
                strB10 = obVar4.b();
                numX10 = jg.x(obVar4.b(), q7Var8);
                if (numX10 != null) {
                    throw new IllegalArgumentException(str);
                }
                file19 = file18;
                str45 = str44;
                listB2 = g1.b(file19, strB10, q7Var8, str45, numX10.intValue());
                if (listB2.isEmpty()) {
                    jSONArray3 = new JSONArray();
                    while (r32.hasNext()) {
                        String str7117 = str45;
                        q7 q7Var19 = q7Var8;
                        JSONObject jSONObjectPut1117 = new JSONObject().put("recipe", wfVar8.f()).put("originalSha256", wfVar8.d()).put(str18, wfVar8.g()).put(str20, wfVar8.c());
                        jSONArray4 = new JSONArray();
                        while (r37.hasNext()) {
                            jSONArray4.put(new JSONObject().put("classPath", vfVar.a()).put("originalClassSha256", vfVar.b()).put("patchClassSha256", vfVar.c()));
                            str20 = str20;
                            str18 = str18;
                        }
                        jSONArray3.put(jSONObjectPut1117.put("classPatches", jSONArray4).put("otherEntryPayloadsUnchanged", wfVar8.e()).put("changedMethodAnnotations", 1).put(str30, false).put("serverFireLogicRetained", true).put("wholeMixinMovedOrRemoved", false));
                        q7Var8 = q7Var19;
                        str45 = str7117;
                        str20 = str20;
                        str18 = str18;
                    }
                    str46 = str18;
                    str47 = str20;
                    q7Var9 = q7Var8;
                    str48 = str45;
                    File file41111 = new File(file19, "mchost-client-method-role-compatibility.json");
                    str49 = str42;
                    str50 = str36;
                    String string2110 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray3).toString();
                    kotlin.jvm.internal.m.e(string2110, str24);
                    hg.l.H(file41111, string2110);
                } else {
                    str46 = "resultSha256";
                    str47 = "originalBackup";
                    q7Var9 = q7Var8;
                    str48 = str45;
                    str49 = str42;
                    str50 = str36;
                }
                List list10 = gg.f3814a;
                strB11 = obVar4.b();
                q7Var10 = q7Var9;
                numX11 = jg.x(obVar4.b(), q7Var10);
                if (numX11 != null) {
                    throw new IllegalArgumentException(str);
                }
                str51 = str48;
                listA8 = gg.a(file19, strB11, q7Var10, str51, numX11.intValue());
                if (listA8.isEmpty()) {
                    jSONArray = new JSONArray();
                    it3 = listA8.iterator();
                    while (it3.hasNext()) {
                        eg egVar4 = (eg) it3.next();
                        Iterator it118 = it3;
                        String str7118 = str51;
                        String str7119 = str19;
                        JSONObject jSONObjectPut1118 = new JSONObject().put(str21, egVar4.j()).put(str19, egVar4.g()).put(str46, egVar4.k()).put(str47, egVar4.e()).put("classPath", egVar4.d()).put("originalClassSha256", egVar4.f()).put("patchClassSha256", egVar4.i()).put(str15, egVar4.h());
                        jSONArray2 = new JSONArray();
                        String str71110 = str15;
                        arrayList2 = (ArrayList) egVar4.c();
                        size2 = arrayList2.size();
                        String str87 = str21;
                        i13 = 0;
                        while (i13 < size2) {
                            Object obj111 = arrayList2.get(i13);
                            i13++;
                            cg cgVar4 = (cg) obj111;
                            jSONArray2.put(new JSONObject().put("classPath", cgVar4.a()).put("originalClassSha256", cgVar4.b()).put("patchClassSha256", cgVar4.c()));
                            size2 = size2;
                            arrayList2 = arrayList2;
                        }
                        jSONArray.put(jSONObjectPut1118.put("classPatches", jSONArray2).put(str28, egVar4.b()).put(str30, egVar4.a()));
                        it3 = it118;
                        str19 = str7119;
                        str51 = str7118;
                        str21 = str87;
                        str15 = str71110;
                    }
                    str52 = str19;
                    str53 = str21;
                    str54 = str51;
                    File file41112 = new File(file19, "mchost-common-config-field-compatibility.json");
                    String string1110 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray).toString();
                    kotlin.jvm.internal.m.e(string1110, str24);
                    hg.l.H(file41112, string1110);
                } else {
                    str52 = "originalSha256";
                    str53 = "recipe";
                    str54 = str51;
                }
                strB12 = obVar4.b();
                numX12 = jg.x(obVar4.b(), q7Var10);
                if (numX12 != null) {
                    throw new IllegalArgumentException(str);
                }
                str55 = str54;
                rjVarD = sj.d(file19, strB12, q7Var10, str55, numX12.intValue());
                if (rjVarD != null) {
                    File file41113 = new File(file19, "mchost-stacc-compatibility.json");
                    str57 = str52;
                    str58 = str53;
                    JSONObject jSONObjectPut1119 = s.f0.t(str58, "reviewed-stacc-153-original-field-annotation", str57, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f").put(str46, "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649");
                    String strA6 = rjVarD.a();
                    str59 = str47;
                    str56 = "changedClasses";
                    String strK215 = a4.a.k(jSONObjectPut1119.put(str59, strA6).put("originalJarCount", rjVarD.b()).put("otherOriginalJarsUnchanged", true).put(str56, 1).put(str28, 1).put(str30, false), str49, true, str50, false);
                    kotlin.jvm.internal.m.e(strK215, str24);
                    hg.l.H(file41113, strK215);
                } else {
                    str56 = r12;
                    str57 = str52;
                    str58 = str53;
                    str59 = str47;
                }
                strB13 = obVar4.b();
                numX13 = jg.x(obVar4.b(), q7Var10);
                if (numX13 != null) {
                    throw new IllegalArgumentException(str);
                }
                uVarE = v.e(file19, strB13, q7Var10, str55, numX13.intValue());
                if (uVarE != null) {
                    File file41114 = new File(file19, "mchost-besmirchment-compatibility.json");
                    str61 = str46;
                    str60 = "otherOriginalJarsUnchanged";
                    String string1111 = s.f0.t(str58, "author-besmirchment-1201-2-common-annotations", str57, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83").put(str61, "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3").put(str59, uVarE.a()).put("originalJarCount", uVarE.b()).put(str60, true).put(str56, 13).put(str28, 14).put(str30, false).put(str49, true).put("authorCommit", "0160a86e8981736daaa8647ea501d2404d41fadf").put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string1111, str24);
                    hg.l.H(file41114, string1111);
                } else {
                    str60 = r1;
                    str61 = str46;
                }
                LinkedHashMap linkedHashMap4 = wh.f5216a;
                strB14 = obVar4.b();
                numX14 = jg.x(obVar4.b(), q7Var10);
                if (numX14 != null) {
                    throw new IllegalArgumentException(str);
                }
                vhVarA = wh.a(file19, strB14, q7Var10, str55, numX14.intValue());
                if (vhVarA != null) {
                    File file41115 = new File(file19, "mchost-truncated-directory-recovery.json");
                    JSONObject jSONObjectPut11110 = new JSONObject().put(str58, vhVarA.c()).put(str57, vhVarA.b()).put(str61, vhVarA.d()).put(str59, vhVarA.a()).put("allEntryPayloadsUnchanged", true).put(str30, false).put(str60, true);
                    str62 = str49;
                    String strK216 = a4.a.k(jSONObjectPut11110, str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK216, str24);
                    hg.l.H(file41115, strK216);
                } else {
                    str62 = str49;
                }
                List list11 = o3.f4484a;
                strB15 = obVar4.b();
                numX15 = jg.x(obVar4.b(), q7Var10);
                if (numX15 != null) {
                    throw new IllegalArgumentException(str);
                }
                m3VarA = o3.a(file19, strB15, q7Var10, str55, numX15.intValue());
                if (m3VarA != null) {
                    File file41116 = new File(file9.getParentFile(), "dedicated-server-compatibility.json");
                    str63 = "originalJarCount";
                    String strK217 = a4.a.k(new JSONObject().put(str58, m3VarA.d()).put("originalModSha512", m3VarA.c()).put("bridgeSha256", m3VarA.a()).put(str63, m3VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK217, str24);
                    hg.l.H(file41116, strK217);
                } else {
                    str63 = r2;
                }
                strB16 = obVar4.b();
                numX16 = jg.x(obVar4.b(), q7Var10);
                if (numX16 != null) {
                    throw new IllegalArgumentException(str);
                }
                b1VarB = c1.b(file19, strB16, q7Var10, str55, numX16.intValue());
                if (b1VarB != null) {
                    File file41117 = new File(file9.getParentFile(), "completeconfig-server-field-compatibility.json");
                    String strK312 = a4.a.k(s.f0.t(str58, "reviewed-completeconfig-250-server-checkbox-field", "bridgeSha256", "48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8").put(str63, b1VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK312, str24);
                    hg.l.H(file41117, strK312);
                }
                strB17 = obVar4.b();
                numX17 = jg.x(obVar4.b(), q7Var10);
                if (numX17 != null) {
                    throw new IllegalArgumentException(str);
                }
                hiVarC = ii.c(file19, strB17, q7Var10, str55, numX17.intValue());
                if (hiVarC != null) {
                    File file41118 = new File(file9.getParentFile(), "reviewed-ryo-023-unreachable-client-signatures.json");
                    String strK313 = a4.a.k(s.f0.t(str58, "reviewed-ryo-023-unreachable-client-signatures", "bridgeSha256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f").put(str63, hiVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK313, str24);
                    hg.l.H(file41118, strK313);
                }
                strB18 = obVar4.b();
                numX18 = jg.x(obVar4.b(), q7Var10);
                if (numX18 != null) {
                    throw new IllegalArgumentException(str);
                }
                k3VarH = l3.h(file19, strB18, q7Var10, str55, numX18.intValue());
                if (k3VarH != null) {
                    File file41119 = new File(file9.getParentFile(), "reviewed-dh-221-forge-server-listeners.json");
                    String strK314 = a4.a.k(s.f0.t(str58, "reviewed-dh-221-forge-server-listeners", "bridgeSha256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd").put(str63, k3VarH.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK314, str24);
                    hg.l.H(file41119, strK314);
                }
                strB19 = obVar4.b();
                numX19 = jg.x(obVar4.b(), q7Var10);
                if (numX19 != null) {
                    throw new IllegalArgumentException(str);
                }
                i3VarC = j3.c(file19, strB19, q7Var10, str55, numX19.intValue());
                if (i3VarC != null) {
                    file25 = new File(file19, "mchost-dh210-compatibility.json");
                    if (file25.createNewFile()) {
                        throw new IllegalStateException(str9);
                    }
                    String strK315 = a4.a.k(s.f0.t(str58, "reviewed-dh-210-forge-server-listeners", "bridgeSha256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a").put(str63, i3VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK315, str24);
                    hg.l.H(file25, strK315);
                }
                str64 = str9;
                strB20 = obVar4.b();
                numX20 = jg.x(obVar4.b(), q7Var10);
                if (numX20 != null) {
                    throw new IllegalArgumentException(str);
                }
                e0VarE = f0.e(file19, strB20, q7Var10, str55, numX20.intValue());
                if (e0VarE != null) {
                    File file51110 = new File(file9.getParentFile(), "cbc-server-visual-compatibility.json");
                    String strK316 = a4.a.k(s.f0.t(str58, "reviewed-cbc-510-server-visual-linkage", "bridgeSha256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab").put(str63, e0VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK316, str24);
                    hg.l.H(file51110, strK316);
                }
                strB21 = obVar4.b();
                numX21 = jg.x(obVar4.b(), q7Var10);
                if (numX21 != null) {
                    throw new IllegalArgumentException(str);
                }
                m5VarC = n5.c(file19, strB21, q7Var10, str55, numX21.intValue());
                if (m5VarC != null) {
                    File file51111 = new File(file9.getParentFile(), "lan-client-methods-compatibility.json");
                    String strK317 = a4.a.k(s.f0.t(str58, "reviewed-lan-176-client-method-linkage", "bridgeSha256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa").put(str63, m5VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK317, str24);
                    hg.l.H(file51111, strK317);
                }
                strB22 = obVar4.b();
                numX22 = jg.x(obVar4.b(), q7Var10);
                if (numX22 != null) {
                    throw new IllegalArgumentException(str);
                }
                z4VarG = a5.g(file19, strB22, q7Var10, str55, numX22.intValue());
                if (z4VarG != null) {
                    File file51112 = new File(file9.getParentFile(), "forge-lan-client-methods-compatibility.json");
                    String strK11110 = a4.a.k(s.f0.t(str58, "reviewed-forge-lan-176-client-method-linkage", "bridgeSha256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f").put(str63, z4VarG.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11110, str24);
                    hg.l.H(file51112, strK11110);
                }
                strB23 = obVar4.b();
                numX23 = jg.x(obVar4.b(), q7Var10);
                if (numX23 != null) {
                    throw new IllegalArgumentException(str);
                }
                mjVarB = nj.b(file19, strB23, q7Var10, str55, numX23.intValue());
                if (mjVarB != null) {
                    File file51113 = new File(file9.getParentFile(), "skeletal-server-render-compatibility.json");
                    String strK11111 = a4.a.k(s.f0.t(str58, "reviewed-skeletal-133-server-render-role", "bridgeSha256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe").put(str63, mjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11111, str24);
                    hg.l.H(file51113, strK11111);
                }
                strB24 = obVar4.b();
                numX24 = jg.x(obVar4.b(), q7Var10);
                if (numX24 != null) {
                    throw new IllegalArgumentException(str);
                }
                w5VarA = x5.a(file19, strB24, q7Var10, str55, numX24.intValue());
                if (w5VarA != null) {
                    file24 = new File(file19, "mchost-minemenu-keys-compatibility.json");
                    if (file24.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK11112 = a4.a.k(s.f0.t(str58, "reviewed-minemenu-1123-client-key-reflection", "bridgeSha256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d").put(str63, w5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11112, str24);
                    hg.l.H(file24, strK11112);
                }
                strB25 = obVar4.b();
                numX25 = jg.x(obVar4.b(), q7Var10);
                if (numX25 != null) {
                    throw new IllegalArgumentException(str);
                }
                ocVarC = pc.c(file19, strB25, q7Var10, str55, numX25.intValue());
                if (ocVarC != null) {
                    file23 = new File(file19, "mchost-original-armor-contract.json");
                    if (file23.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK11113 = a4.a.k(s.f0.t(str58, "reviewed-original-armor-name-contract", "bridgeSha256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb").put(str63, ocVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11113, str24);
                    hg.l.H(file23, strK11113);
                }
                strB26 = obVar4.b();
                numX26 = jg.x(obVar4.b(), q7Var10);
                if (numX26 != null) {
                    throw new IllegalArgumentException(str);
                }
                qcVarE = rc.e(file19, strB26, q7Var10, str55, numX26.intValue());
                if (qcVarE != null) {
                    file22 = new File(file19, "mchost-original-service-discovery.json");
                    if (file22.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK11114 = a4.a.k(s.f0.t(str58, "reviewed-original-service-loader-choice", "bridgeSha256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da").put(str63, qcVarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11114, str24);
                    hg.l.H(file22, strK11114);
                }
                strB27 = obVar4.b();
                numX27 = jg.x(obVar4.b(), q7Var10);
                if (numX27 != null) {
                    throw new IllegalArgumentException(str);
                }
                f1VarA = g1.a(file19, strB27, q7Var10, str55, numX27.intValue());
                if (f1VarA != null) {
                    file21 = new File(file19, "mchost-core38-watcher-lifecycle.json");
                    if (file21.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK11115 = a4.a.k(s.f0.t(str58, "reviewed-core38-watcher-121-shutdown", "bridgeSha256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c").put(str63, f1VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11115, str24);
                    hg.l.H(file21, strK11115);
                }
                strB28 = obVar4.b();
                numX28 = jg.x(obVar4.b(), q7Var10);
                if (numX28 != null) {
                    throw new IllegalArgumentException(str);
                }
                d1VarC = e1.c(file19, strB28, q7Var10, str55, numX28.intValue());
                if (d1VarC != null) {
                    File file51114 = new File(file9.getParentFile(), "skeleton-server-config-directory-compatibility.json");
                    String strK11116 = a4.a.k(s.f0.t(str58, "reviewed-skeleton-101-server-config-directory", "bridgeSha256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a").put(str63, d1VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11116, str24);
                    hg.l.H(file51114, strK11116);
                }
                strB29 = obVar4.b();
                numX29 = jg.x(obVar4.b(), q7Var10);
                if (numX29 != null) {
                    throw new IllegalArgumentException(str);
                }
                s5VarB = t5.b(file19, strB29, q7Var10, str55, numX29.intValue());
                if (s5VarB != null) {
                    File file51115 = new File(file9.getParentFile(), "mana-optional-integration-compatibility.json");
                    String strK11117 = a4.a.k(s.f0.t(str58, "reviewed-mana-103-optional-provider-presence", "bridgeSha256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3").put(str63, s5VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11117, str24);
                    hg.l.H(file51115, strK11117);
                }
                strB30 = obVar4.b();
                numX30 = jg.x(obVar4.b(), q7Var10);
                if (numX30 != null) {
                    throw new IllegalArgumentException(str);
                }
                i5VarE = j5.e(file19, strB30, q7Var10, str55, numX30.intValue());
                if (i5VarE != null) {
                    File file51116 = new File(file9.getParentFile(), "jamlib-server-menu-compatibility.json");
                    String strK11118 = a4.a.k(s.f0.t(str58, "reviewed-jamlib-107-server-menu-linkage", "bridgeSha256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594").put(str63, i5VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11118, str24);
                    hg.l.H(file51116, strK11118);
                }
                strB31 = obVar4.b();
                numX31 = jg.x(obVar4.b(), q7Var10);
                if (numX31 != null) {
                    throw new IllegalArgumentException(str);
                }
                gjVarB = hj.b(file19, strB31, q7Var10, str55, numX31.intValue());
                if (gjVarB != null) {
                    File file51117 = new File(file9.getParentFile(), "server-player-selector-compatibility.json");
                    String strK11119 = a4.a.k(s.f0.t(str58, "reviewed-server-player-selector153", "bridgeSha256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784").put(str63, gjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK11119, str24);
                    hg.l.H(file51117, strK11119);
                }
                Object obj112 = mc.f4330a;
                strB32 = obVar4.b();
                numX32 = jg.x(obVar4.b(), q7Var10);
                if (numX32 != null) {
                    throw new IllegalArgumentException(str);
                }
                lcVarA = mc.a(file19, strB32, q7Var10, str55, numX32.intValue());
                if (lcVarA != null) {
                    File file51118 = new File(file9.getParentFile(), "optional-datapack-condition-compatibility.json");
                    str65 = str59;
                    String string1112 = s.f0.t(str58, "reviewed-optional-apotheosis-module-conditions", str57, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32").put(str61, lcVarA.c()).put("changedResources", lcVarA.a()).put("otherEntriesUnchanged", true).put(str65, lcVarA.b()).put(str62, true).put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string1112, str24);
                    hg.l.H(file51118, string1112);
                } else {
                    str65 = str59;
                }
                Set set7 = n0.f4367a;
                strB33 = obVar4.b();
                numX33 = jg.x(obVar4.b(), q7Var10);
                if (numX33 != null) {
                    throw new IllegalArgumentException(str);
                }
                m0VarA = n0.a(file19, strB33, q7Var10, str55, numX33.intValue());
                if (m0VarA != null) {
                    File file51119 = new File(file9.getParentFile(), "chunk-request-compatibility.json");
                    String strK218 = a4.a.k(new JSONObject().put(str58, m0VarA.c()).put("bridgeSha256", m0VarA.a()).put(str63, m0VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK218, str24);
                    hg.l.H(file51119, strK218);
                }
                file20 = new File(file19, "mchost-lifecycle-compatibility.json");
                if (file20.exists()) {
                    break;
                }
                throw new IllegalArgumentException("Reserved lifecycle metadata path already belongs to the archive");
            case 5:
                int i16 = nbVar2.J;
                int i17 = nbVar2.I;
                Iterator it20 = nbVar2.H;
                kg.h hVar10 = nbVar2.G;
                we.m mVar5 = nbVar2.F;
                List list12 = nbVar2.E;
                wb wbVar7 = nbVar2.D;
                tb tbVar4 = nbVar2.C;
                ag.h hVar11 = nbVar2.f4426f;
                File file70 = nbVar2.f4425e;
                n6 n6Var8 = nbVar2.f4424d;
                String str88 = nbVar2.f4423c;
                q7 q7Var20 = nbVar2.f4422b;
                ob obVar9 = nbVar2.f4421a;
                n5.y(obj);
                str72 = "toString(...)";
                wbVar2 = wbVar7;
                str9 = "Check failed.";
                tbVar2 = tbVar4;
                file7 = file29;
                str = "Required value was null.";
                mVar2 = mVar5;
                file6 = file70;
                mVar = mVar4;
                hVar8 = hVar8;
                obVar4 = obVar9;
                hVar3 = hVar10;
                i11 = i16;
                list = list12;
                str11 = "runtimeCompatibilityCertified";
                n6Var = n6Var6;
                hVar2 = hVar11;
                str13 = str88;
                str12 = "normalInstaller";
                it = it20;
                n6Var4 = n6Var8;
                z6Var = z6Var;
                i10 = i17;
                q7Var5 = q7Var20;
                while (it.hasNext()) {
                    next = it.next();
                    aVar = aVar5;
                    i12 = i11 + 1;
                    if (i11 < 0) {
                        th.N();
                        throw null;
                    }
                    jb jbVar5 = (jb) next;
                    ug.e0.o(nbVar2.getContext());
                    File fileT5 = sj.t(file6, jbVar5.c());
                    z6 z6Var6 = (z6) mVar2.f35031a;
                    kb kbVar5 = new kb(hVar3, i11, list, null);
                    nbVar2.f4421a = obVar4;
                    nbVar2.f4422b = q7Var5;
                    nbVar2.f4423c = str13;
                    nbVar2.f4424d = n6Var4;
                    nbVar2.f4425e = file6;
                    nbVar2.f4426f = hVar2;
                    nbVar2.C = tbVar2;
                    nbVar2.D = wbVar2;
                    nbVar2.E = list;
                    nbVar2.F = mVar2;
                    nbVar2.G = hVar3;
                    nbVar2.H = it;
                    i10 = i10;
                    nbVar2.I = i10;
                    i11 = i12;
                    nbVar2.J = i11;
                    list2 = list;
                    nbVar2.L = 5;
                    mVar3 = mVar2;
                    it2 = it;
                    objE = z6Var6.e(jbVar5, fileT5, kbVar5, nbVar2);
                    aVar5 = aVar;
                    if (objE == aVar5) {
                        return aVar5;
                    }
                    mVar2 = mVar3;
                    list = list2;
                    it = it2;
                }
                tcVar = tc.D;
                lC = cg.f.c(0L);
                lC2 = cg.f.c(0L);
                nbVar2.f4421a = obVar4;
                nbVar2.f4422b = q7Var5;
                nbVar2.f4423c = str13;
                nbVar2.f4424d = n6Var4;
                nbVar2.f4425e = file6;
                nbVar2.f4426f = hVar2;
                nbVar2.C = tbVar2;
                nbVar2.D = wbVar2;
                nbVar2.E = null;
                nbVar2.F = null;
                nbVar2.G = null;
                nbVar2.H = null;
                nbVar2.L = 6;
                hVar4 = hVar2;
                file8 = file6;
                if (nbVar2.M.a(tcVar, lC, lC2, "Applying server configuration…", nbVar2) == aVar5) {
                    return aVar5;
                }
                q7Var6 = q7Var5;
                str14 = str13;
                tbVar3 = tbVar2;
                file9 = file7;
                sj.n(file9, file8, tbVar3.c(), new z3(10, hVar4));
                strB = obVar4.b();
                numX = jg.x(obVar4.b(), q7Var6);
                if (numX != null) {
                    throw new IllegalArgumentException(str);
                }
                q7Var7 = q7Var6;
                listA2 = ig.f3992a.a(file8, strB, q7Var7, str14, numX.intValue());
                zIsEmpty = listA2.isEmpty();
                str15 = "otherEntryPayloadsUnchanged";
                str16 = "changedAnnotations";
                str17 = "bytecodeChanged";
                str18 = "resultSha256";
                str19 = "originalSha256";
                str20 = "originalBackup";
                wb wbVar8 = wbVar2;
                str21 = "recipe";
                if (zIsEmpty) {
                    wf wfVar117 = (wf) wf.m.E0(listA2);
                    File file31115 = new File(file8, "mchost-datapack-validator-compatibility.json");
                    str22 = str12;
                    str23 = str11;
                    String string1113 = new JSONObject().put(str22, true).put(str23, false).put("symlinkValidationPreserved", true).put("recipe", wfVar117.f()).put("originalSha256", wfVar117.d()).put("resultSha256", wfVar117.g()).put("originalBackup", wfVar117.c()).put("bytecodeChanged", true).put("changedAnnotations", 0).put("otherEntryPayloadsUnchanged", wfVar117.e()).put("ownBridgeSha256", "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f").toString();
                    str24 = str72;
                    kotlin.jvm.internal.m.e(string1113, str24);
                    hg.l.H(file31115, string1113);
                } else {
                    str22 = str12;
                    str23 = str11;
                    str24 = str72;
                }
                strB2 = obVar4.b();
                numX2 = jg.x(obVar4.b(), q7Var7);
                if (numX2 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA3 = xh.f5301a.a(file8, strB2, q7Var7, str14, numX2.intValue());
                file10 = file8;
                str25 = str14;
                if (listA3.isEmpty()) {
                    File file31116 = new File(file10, "mchost-waila-client-plugin-compatibility.json");
                    JSONObject jSONObjectPut11111 = new JSONObject().put(str22, true).put(str23, false).put("serverGameplayClassesPreserved", true);
                    jSONArray11 = new JSONArray();
                    it8 = listA3.iterator();
                    while (it8.hasNext()) {
                        Iterator it119 = it8;
                        wf wfVar118 = (wf) it8.next();
                        jSONArray11.put(new JSONObject().put("recipe", wfVar118.f()).put("originalSha256", wfVar118.d()).put("resultSha256", wfVar118.g()).put("originalBackup", wfVar118.c()).put("bytecodeChanged", wfVar118.f5212h).put("otherEntryPayloadsUnchanged", wfVar118.e()));
                        str22 = str22;
                        it8 = it119;
                        file10 = file10;
                    }
                    file11 = file10;
                    str26 = str22;
                    String string1114 = jSONObjectPut11111.put("repairs", jSONArray11).toString();
                    kotlin.jvm.internal.m.e(string1114, str24);
                    hg.l.H(file31116, string1114);
                } else {
                    file11 = file10;
                    str26 = str22;
                }
                Object obj113 = bh.f3315a;
                strB3 = obVar4.b();
                numX3 = jg.x(obVar4.b(), q7Var7);
                if (numX3 != null) {
                    throw new IllegalArgumentException(str);
                }
                file12 = file11;
                listA4 = bh.a(file12, strB3, q7Var7, str25, numX3.intValue());
                if (listA4.isEmpty()) {
                    File file31117 = new File(file12, "mchost-mainhttp-bootstrap-compatibility.json");
                    str27 = str26;
                    str29 = str23;
                    JSONObject jSONObjectPut11112 = new JSONObject().put(str27, true).put(str29, false).put("realProvidersAndActivationCallbacksPreserved", true);
                    jSONArray10 = new JSONArray();
                    it7 = listA4.iterator();
                    while (it7.hasNext()) {
                        wf wfVar119 = (wf) it7.next();
                        File file31118 = file12;
                        String str71111 = str16;
                        jSONArray10.put(new JSONObject().put("recipe", wfVar119.f()).put("originalSha256", wfVar119.d()).put("resultSha256", wfVar119.g()).put("originalBackup", wfVar119.c()).put(str17, true).put(str71111, 0).put("otherEntryPayloadsUnchanged", wfVar119.e()));
                        it7 = it7;
                        str17 = str17;
                        str16 = str71111;
                        file12 = file31118;
                    }
                    file13 = file12;
                    str28 = str16;
                    str30 = str17;
                    String string2111 = jSONObjectPut11112.put("repairs", jSONArray10).toString();
                    kotlin.jvm.internal.m.e(string2111, str24);
                    hg.l.H(file31117, string2111);
                } else {
                    file13 = file12;
                    str27 = str26;
                    str28 = str16;
                    str29 = str23;
                    str30 = "bytecodeChanged";
                }
                strB4 = obVar4.b();
                numX4 = jg.x(obVar4.b(), q7Var7);
                if (numX4 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA5 = hg.f3908a.a(file13, strB4, q7Var7, str25, numX4.intValue());
                file14 = file13;
                str31 = "allAuthorClassesUnchanged";
                if (listA5.isEmpty()) {
                    File file31119 = new File(file14, "mchost-client-render-mixin-role.json");
                    JSONObject jSONObjectPut11113 = new JSONObject().put(str27, true).put(str29, false).put("allAuthorClassesUnchanged", true).put("serverCommonMixinsPreserved", true);
                    jSONArray9 = new JSONArray();
                    it6 = listA5.iterator();
                    while (it6.hasNext()) {
                        Iterator it1110 = it6;
                        wf wfVar1110 = (wf) it6.next();
                        jSONArray9.put(new JSONObject().put("recipe", wfVar1110.f()).put("originalSha256", wfVar1110.d()).put("resultSha256", wfVar1110.g()).put("originalBackup", wfVar1110.c()).put(str30, wfVar1110.f5212h).put(str28, wfVar1110.f5211g).put("otherEntryPayloadsUnchanged", wfVar1110.e()));
                        str27 = str27;
                        it6 = it1110;
                        str29 = str29;
                        str31 = str31;
                    }
                    str32 = str31;
                    str33 = str27;
                    str34 = str29;
                    String string2112 = jSONObjectPut11113.put("repairs", jSONArray9).toString();
                    kotlin.jvm.internal.m.e(string2112, str24);
                    hg.l.H(file31119, string2112);
                } else {
                    str32 = "allAuthorClassesUnchanged";
                    str33 = str27;
                    str34 = str29;
                }
                hhVar = hh.f3909a;
                strB5 = obVar4.b();
                numX5 = jg.x(obVar4.b(), q7Var7);
                if (numX5 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA6 = hhVar.a(file14, strB5, q7Var7, str25, numX5.intValue());
                kgVar = kg.f4166a;
                strB6 = obVar4.b();
                numX6 = jg.x(obVar4.b(), q7Var7);
                if (numX6 != null) {
                    throw new IllegalArgumentException(str);
                }
                arrayListA0 = wf.m.A0(kgVar.a(file14, strB6, q7Var7, str25, numX6.intValue()), listA6);
                if (arrayListA0.isEmpty()) {
                    jSONArray8 = new JSONArray();
                    size3 = arrayListA0.size();
                    while (i14 < size3) {
                        gh ghVar5 = (gh) arrayListA0.get(i14);
                        jSONArray8.put(new JSONObject().put("recipe", ghVar5.e()).put("originalSha256", ghVar5.c()).put("resultSha256", ghVar5.f()).put("originalBackup", ghVar5.b()).put("changedEntries", new JSONArray((Collection) ghVar5.a())).put("otherEntryPayloadsUnchanged", ghVar5.d()).put("changedClasses", 0).put(str28, 0).put(str30, false).put(str32, true).put("allBiomeTagsUnchanged", true).put("allNestedProvidersUnchanged", true));
                        arrayListA0 = arrayListA0;
                        size3 = size3;
                    }
                    File file311110 = new File(file14, "mchost-passive-forge-data-compatibility.json");
                    str35 = str33;
                    str36 = str34;
                    String string2113 = new JSONObject().put(str35, true).put(str36, false).put("repairs", jSONArray8).toString();
                    kotlin.jvm.internal.m.e(string2113, str24);
                    hg.l.H(file311110, string2113);
                } else {
                    str35 = str33;
                    str36 = str34;
                }
                strB7 = obVar4.b();
                numX7 = jg.x(obVar4.b(), q7Var7);
                if (numX7 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA7 = fh.f3717a.a(r7, strB7, q7Var7, str25, numX7.intValue());
                q7Var8 = q7Var7;
                str37 = str25;
                if (listA7.isEmpty()) {
                    File file326 = new File(file14, "mchost-neoforge-client-entrypoint-compatibility.json");
                    JSONObject jSONObjectPut11114 = new JSONObject().put(str35, true).put(str36, false).put("serverDataAndCodePreserved", true);
                    jSONArray7 = new JSONArray();
                    it5 = listA7.iterator();
                    while (it5.hasNext()) {
                        Iterator it1111 = it5;
                        wf wfVar1111 = (wf) it5.next();
                        jSONArray7.put(new JSONObject().put("recipe", wfVar1111.f()).put("originalSha256", wfVar1111.d()).put("resultSha256", wfVar1111.g()).put("originalBackup", wfVar1111.c()).put(str30, wfVar1111.f5212h).put(str28, wfVar1111.f5211g).put("otherEntryPayloadsUnchanged", wfVar1111.e()));
                        str35 = str35;
                        it5 = it1111;
                        str37 = str37;
                    }
                    str38 = str35;
                    str39 = str37;
                    String string2114 = jSONObjectPut11114.put("repairs", jSONArray7).toString();
                    kotlin.jvm.internal.m.e(string2114, str24);
                    hg.l.H(file326, string2114);
                } else {
                    str38 = str35;
                    str39 = str37;
                }
                strB8 = obVar4.b();
                numX8 = jg.x(obVar4.b(), q7Var8);
                if (numX8 != null) {
                    throw new IllegalArgumentException(str);
                }
                file15 = file14;
                str40 = str39;
                listD = e1.d(file15, strB8, q7Var8, str40, numX8.intValue());
                if (listD.isEmpty()) {
                    File file327 = new File(file15, "mchost-client-event-subscriber-compatibility.json");
                    String str71112 = str38;
                    str42 = str71112;
                    str67 = str36;
                    JSONObject jSONObjectPut11115 = new JSONObject().put(str71112, true).put(str67, false);
                    jSONArray6 = new JSONArray();
                    while (r32.hasNext()) {
                        String str71113 = str67;
                        jSONArray6.put(new JSONObject().put("recipe", wfVar6.f()).put("originalSha256", wfVar6.d()).put("resultSha256", wfVar6.g()).put("originalBackup", wfVar6.c()).put(str30, wfVar6.f5212h).put(str28, wfVar6.f5211g).put("otherEntryPayloadsUnchanged", wfVar6.e()));
                        file15 = file15;
                        str40 = str40;
                        str67 = str71113;
                    }
                    str36 = str67;
                    file16 = file15;
                    str41 = str40;
                    String string2115 = jSONObjectPut11115.put("repairs", jSONArray6).toString();
                    kotlin.jvm.internal.m.e(string2115, str24);
                    hg.l.H(file327, string2115);
                } else {
                    file16 = file15;
                    str41 = str40;
                    str42 = str38;
                }
                strB9 = obVar4.b();
                numX9 = jg.x(obVar4.b(), q7Var8);
                if (numX9 != null) {
                    throw new IllegalArgumentException(str);
                }
                file17 = file16;
                str43 = str41;
                listB = nh.b(file17, strB9, q7Var8, str43, numX9.intValue());
                if (listB.isEmpty()) {
                    File file411110 = new File(file17, "mchost-scoreboard-lifecycle-compatibility.json");
                    JSONObject jSONObjectPut11116 = new JSONObject().put(str42, true).put(str36, false).put("ownBridgeSha256", "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a");
                    jSONArray5 = new JSONArray();
                    it4 = listB.iterator();
                    while (it4.hasNext()) {
                        Iterator it1112 = it4;
                        wf wfVar1112 = (wf) it4.next();
                        jSONArray5.put(new JSONObject().put("recipe", wfVar1112.f()).put("originalSha256", wfVar1112.d()).put("resultSha256", wfVar1112.g()).put("originalBackup", wfVar1112.c()).put(str30, wfVar1112.f5212h).put(str28, wfVar1112.f5211g).put("otherEntryPayloadsUnchanged", wfVar1112.e()));
                        file17 = file17;
                        it4 = it1112;
                        str43 = str43;
                    }
                    file18 = file17;
                    str44 = str43;
                    String string2116 = jSONObjectPut11116.put("repairs", jSONArray5).toString();
                    kotlin.jvm.internal.m.e(string2116, str24);
                    hg.l.H(file411110, string2116);
                } else {
                    file18 = file17;
                    str44 = str43;
                }
                strB10 = obVar4.b();
                numX10 = jg.x(obVar4.b(), q7Var8);
                if (numX10 != null) {
                    throw new IllegalArgumentException(str);
                }
                file19 = file18;
                str45 = str44;
                listB2 = g1.b(file19, strB10, q7Var8, str45, numX10.intValue());
                if (listB2.isEmpty()) {
                    jSONArray3 = new JSONArray();
                    while (r32.hasNext()) {
                        String str71114 = str45;
                        q7 q7Var110 = q7Var8;
                        JSONObject jSONObjectPut11117 = new JSONObject().put("recipe", wfVar8.f()).put("originalSha256", wfVar8.d()).put(str18, wfVar8.g()).put(str20, wfVar8.c());
                        jSONArray4 = new JSONArray();
                        while (r37.hasNext()) {
                            jSONArray4.put(new JSONObject().put("classPath", vfVar.a()).put("originalClassSha256", vfVar.b()).put("patchClassSha256", vfVar.c()));
                            str20 = str20;
                            str18 = str18;
                        }
                        jSONArray3.put(jSONObjectPut11117.put("classPatches", jSONArray4).put("otherEntryPayloadsUnchanged", wfVar8.e()).put("changedMethodAnnotations", 1).put(str30, false).put("serverFireLogicRetained", true).put("wholeMixinMovedOrRemoved", false));
                        q7Var8 = q7Var110;
                        str45 = str71114;
                        str20 = str20;
                        str18 = str18;
                    }
                    str46 = str18;
                    str47 = str20;
                    q7Var9 = q7Var8;
                    str48 = str45;
                    File file411111 = new File(file19, "mchost-client-method-role-compatibility.json");
                    str49 = str42;
                    str50 = str36;
                    String string2117 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray3).toString();
                    kotlin.jvm.internal.m.e(string2117, str24);
                    hg.l.H(file411111, string2117);
                } else {
                    str46 = "resultSha256";
                    str47 = "originalBackup";
                    q7Var9 = q7Var8;
                    str48 = str45;
                    str49 = str42;
                    str50 = str36;
                }
                List list13 = gg.f3814a;
                strB11 = obVar4.b();
                q7Var10 = q7Var9;
                numX11 = jg.x(obVar4.b(), q7Var10);
                if (numX11 != null) {
                    throw new IllegalArgumentException(str);
                }
                str51 = str48;
                listA8 = gg.a(file19, strB11, q7Var10, str51, numX11.intValue());
                if (listA8.isEmpty()) {
                    jSONArray = new JSONArray();
                    it3 = listA8.iterator();
                    while (it3.hasNext()) {
                        eg egVar5 = (eg) it3.next();
                        Iterator it1113 = it3;
                        String str71115 = str51;
                        String str71116 = str19;
                        JSONObject jSONObjectPut11118 = new JSONObject().put(str21, egVar5.j()).put(str19, egVar5.g()).put(str46, egVar5.k()).put(str47, egVar5.e()).put("classPath", egVar5.d()).put("originalClassSha256", egVar5.f()).put("patchClassSha256", egVar5.i()).put(str15, egVar5.h());
                        jSONArray2 = new JSONArray();
                        String str71117 = str15;
                        arrayList2 = (ArrayList) egVar5.c();
                        size2 = arrayList2.size();
                        String str89 = str21;
                        i13 = 0;
                        while (i13 < size2) {
                            Object obj114 = arrayList2.get(i13);
                            i13++;
                            cg cgVar5 = (cg) obj114;
                            jSONArray2.put(new JSONObject().put("classPath", cgVar5.a()).put("originalClassSha256", cgVar5.b()).put("patchClassSha256", cgVar5.c()));
                            size2 = size2;
                            arrayList2 = arrayList2;
                        }
                        jSONArray.put(jSONObjectPut11118.put("classPatches", jSONArray2).put(str28, egVar5.b()).put(str30, egVar5.a()));
                        it3 = it1113;
                        str19 = str71116;
                        str51 = str71115;
                        str21 = str89;
                        str15 = str71117;
                    }
                    str52 = str19;
                    str53 = str21;
                    str54 = str51;
                    File file411112 = new File(file19, "mchost-common-config-field-compatibility.json");
                    String string1115 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray).toString();
                    kotlin.jvm.internal.m.e(string1115, str24);
                    hg.l.H(file411112, string1115);
                } else {
                    str52 = "originalSha256";
                    str53 = "recipe";
                    str54 = str51;
                }
                strB12 = obVar4.b();
                numX12 = jg.x(obVar4.b(), q7Var10);
                if (numX12 != null) {
                    throw new IllegalArgumentException(str);
                }
                str55 = str54;
                rjVarD = sj.d(file19, strB12, q7Var10, str55, numX12.intValue());
                if (rjVarD != null) {
                    File file411113 = new File(file19, "mchost-stacc-compatibility.json");
                    str57 = str52;
                    str58 = str53;
                    JSONObject jSONObjectPut11119 = s.f0.t(str58, "reviewed-stacc-153-original-field-annotation", str57, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f").put(str46, "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649");
                    String strA7 = rjVarD.a();
                    str59 = str47;
                    str56 = "changedClasses";
                    String strK219 = a4.a.k(jSONObjectPut11119.put(str59, strA7).put("originalJarCount", rjVarD.b()).put("otherOriginalJarsUnchanged", true).put(str56, 1).put(str28, 1).put(str30, false), str49, true, str50, false);
                    kotlin.jvm.internal.m.e(strK219, str24);
                    hg.l.H(file411113, strK219);
                } else {
                    str56 = r12;
                    str57 = str52;
                    str58 = str53;
                    str59 = str47;
                }
                strB13 = obVar4.b();
                numX13 = jg.x(obVar4.b(), q7Var10);
                if (numX13 != null) {
                    throw new IllegalArgumentException(str);
                }
                uVarE = v.e(file19, strB13, q7Var10, str55, numX13.intValue());
                if (uVarE != null) {
                    File file411114 = new File(file19, "mchost-besmirchment-compatibility.json");
                    str61 = str46;
                    str60 = "otherOriginalJarsUnchanged";
                    String string1116 = s.f0.t(str58, "author-besmirchment-1201-2-common-annotations", str57, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83").put(str61, "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3").put(str59, uVarE.a()).put("originalJarCount", uVarE.b()).put(str60, true).put(str56, 13).put(str28, 14).put(str30, false).put(str49, true).put("authorCommit", "0160a86e8981736daaa8647ea501d2404d41fadf").put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string1116, str24);
                    hg.l.H(file411114, string1116);
                } else {
                    str60 = r1;
                    str61 = str46;
                }
                LinkedHashMap linkedHashMap5 = wh.f5216a;
                strB14 = obVar4.b();
                numX14 = jg.x(obVar4.b(), q7Var10);
                if (numX14 != null) {
                    throw new IllegalArgumentException(str);
                }
                vhVarA = wh.a(file19, strB14, q7Var10, str55, numX14.intValue());
                if (vhVarA != null) {
                    File file411115 = new File(file19, "mchost-truncated-directory-recovery.json");
                    JSONObject jSONObjectPut111110 = new JSONObject().put(str58, vhVarA.c()).put(str57, vhVarA.b()).put(str61, vhVarA.d()).put(str59, vhVarA.a()).put("allEntryPayloadsUnchanged", true).put(str30, false).put(str60, true);
                    str62 = str49;
                    String strK2110 = a4.a.k(jSONObjectPut111110, str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2110, str24);
                    hg.l.H(file411115, strK2110);
                } else {
                    str62 = str49;
                }
                List list14 = o3.f4484a;
                strB15 = obVar4.b();
                numX15 = jg.x(obVar4.b(), q7Var10);
                if (numX15 != null) {
                    throw new IllegalArgumentException(str);
                }
                m3VarA = o3.a(file19, strB15, q7Var10, str55, numX15.intValue());
                if (m3VarA != null) {
                    File file411116 = new File(file9.getParentFile(), "dedicated-server-compatibility.json");
                    str63 = "originalJarCount";
                    String strK2111 = a4.a.k(new JSONObject().put(str58, m3VarA.d()).put("originalModSha512", m3VarA.c()).put("bridgeSha256", m3VarA.a()).put(str63, m3VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2111, str24);
                    hg.l.H(file411116, strK2111);
                } else {
                    str63 = r2;
                }
                strB16 = obVar4.b();
                numX16 = jg.x(obVar4.b(), q7Var10);
                if (numX16 != null) {
                    throw new IllegalArgumentException(str);
                }
                b1VarB = c1.b(file19, strB16, q7Var10, str55, numX16.intValue());
                if (b1VarB != null) {
                    File file411117 = new File(file9.getParentFile(), "completeconfig-server-field-compatibility.json");
                    String strK318 = a4.a.k(s.f0.t(str58, "reviewed-completeconfig-250-server-checkbox-field", "bridgeSha256", "48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8").put(str63, b1VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK318, str24);
                    hg.l.H(file411117, strK318);
                }
                strB17 = obVar4.b();
                numX17 = jg.x(obVar4.b(), q7Var10);
                if (numX17 != null) {
                    throw new IllegalArgumentException(str);
                }
                hiVarC = ii.c(file19, strB17, q7Var10, str55, numX17.intValue());
                if (hiVarC != null) {
                    File file411118 = new File(file9.getParentFile(), "reviewed-ryo-023-unreachable-client-signatures.json");
                    String strK319 = a4.a.k(s.f0.t(str58, "reviewed-ryo-023-unreachable-client-signatures", "bridgeSha256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f").put(str63, hiVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK319, str24);
                    hg.l.H(file411118, strK319);
                }
                strB18 = obVar4.b();
                numX18 = jg.x(obVar4.b(), q7Var10);
                if (numX18 != null) {
                    throw new IllegalArgumentException(str);
                }
                k3VarH = l3.h(file19, strB18, q7Var10, str55, numX18.intValue());
                if (k3VarH != null) {
                    File file411119 = new File(file9.getParentFile(), "reviewed-dh-221-forge-server-listeners.json");
                    String strK3110 = a4.a.k(s.f0.t(str58, "reviewed-dh-221-forge-server-listeners", "bridgeSha256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd").put(str63, k3VarH.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3110, str24);
                    hg.l.H(file411119, strK3110);
                }
                strB19 = obVar4.b();
                numX19 = jg.x(obVar4.b(), q7Var10);
                if (numX19 != null) {
                    throw new IllegalArgumentException(str);
                }
                i3VarC = j3.c(file19, strB19, q7Var10, str55, numX19.intValue());
                if (i3VarC != null) {
                    file25 = new File(file19, "mchost-dh210-compatibility.json");
                    if (file25.createNewFile()) {
                        throw new IllegalStateException(str9);
                    }
                    String strK3111 = a4.a.k(s.f0.t(str58, "reviewed-dh-210-forge-server-listeners", "bridgeSha256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a").put(str63, i3VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3111, str24);
                    hg.l.H(file25, strK3111);
                }
                str64 = str9;
                strB20 = obVar4.b();
                numX20 = jg.x(obVar4.b(), q7Var10);
                if (numX20 != null) {
                    throw new IllegalArgumentException(str);
                }
                e0VarE = f0.e(file19, strB20, q7Var10, str55, numX20.intValue());
                if (e0VarE != null) {
                    File file511110 = new File(file9.getParentFile(), "cbc-server-visual-compatibility.json");
                    String strK3112 = a4.a.k(s.f0.t(str58, "reviewed-cbc-510-server-visual-linkage", "bridgeSha256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab").put(str63, e0VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3112, str24);
                    hg.l.H(file511110, strK3112);
                }
                strB21 = obVar4.b();
                numX21 = jg.x(obVar4.b(), q7Var10);
                if (numX21 != null) {
                    throw new IllegalArgumentException(str);
                }
                m5VarC = n5.c(file19, strB21, q7Var10, str55, numX21.intValue());
                if (m5VarC != null) {
                    File file511111 = new File(file9.getParentFile(), "lan-client-methods-compatibility.json");
                    String strK3113 = a4.a.k(s.f0.t(str58, "reviewed-lan-176-client-method-linkage", "bridgeSha256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa").put(str63, m5VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3113, str24);
                    hg.l.H(file511111, strK3113);
                }
                strB22 = obVar4.b();
                numX22 = jg.x(obVar4.b(), q7Var10);
                if (numX22 != null) {
                    throw new IllegalArgumentException(str);
                }
                z4VarG = a5.g(file19, strB22, q7Var10, str55, numX22.intValue());
                if (z4VarG != null) {
                    File file511112 = new File(file9.getParentFile(), "forge-lan-client-methods-compatibility.json");
                    String strK111110 = a4.a.k(s.f0.t(str58, "reviewed-forge-lan-176-client-method-linkage", "bridgeSha256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f").put(str63, z4VarG.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111110, str24);
                    hg.l.H(file511112, strK111110);
                }
                strB23 = obVar4.b();
                numX23 = jg.x(obVar4.b(), q7Var10);
                if (numX23 != null) {
                    throw new IllegalArgumentException(str);
                }
                mjVarB = nj.b(file19, strB23, q7Var10, str55, numX23.intValue());
                if (mjVarB != null) {
                    File file511113 = new File(file9.getParentFile(), "skeletal-server-render-compatibility.json");
                    String strK111111 = a4.a.k(s.f0.t(str58, "reviewed-skeletal-133-server-render-role", "bridgeSha256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe").put(str63, mjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111111, str24);
                    hg.l.H(file511113, strK111111);
                }
                strB24 = obVar4.b();
                numX24 = jg.x(obVar4.b(), q7Var10);
                if (numX24 != null) {
                    throw new IllegalArgumentException(str);
                }
                w5VarA = x5.a(file19, strB24, q7Var10, str55, numX24.intValue());
                if (w5VarA != null) {
                    file24 = new File(file19, "mchost-minemenu-keys-compatibility.json");
                    if (file24.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK111112 = a4.a.k(s.f0.t(str58, "reviewed-minemenu-1123-client-key-reflection", "bridgeSha256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d").put(str63, w5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111112, str24);
                    hg.l.H(file24, strK111112);
                }
                strB25 = obVar4.b();
                numX25 = jg.x(obVar4.b(), q7Var10);
                if (numX25 != null) {
                    throw new IllegalArgumentException(str);
                }
                ocVarC = pc.c(file19, strB25, q7Var10, str55, numX25.intValue());
                if (ocVarC != null) {
                    file23 = new File(file19, "mchost-original-armor-contract.json");
                    if (file23.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK111113 = a4.a.k(s.f0.t(str58, "reviewed-original-armor-name-contract", "bridgeSha256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb").put(str63, ocVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111113, str24);
                    hg.l.H(file23, strK111113);
                }
                strB26 = obVar4.b();
                numX26 = jg.x(obVar4.b(), q7Var10);
                if (numX26 != null) {
                    throw new IllegalArgumentException(str);
                }
                qcVarE = rc.e(file19, strB26, q7Var10, str55, numX26.intValue());
                if (qcVarE != null) {
                    file22 = new File(file19, "mchost-original-service-discovery.json");
                    if (file22.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK111114 = a4.a.k(s.f0.t(str58, "reviewed-original-service-loader-choice", "bridgeSha256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da").put(str63, qcVarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111114, str24);
                    hg.l.H(file22, strK111114);
                }
                strB27 = obVar4.b();
                numX27 = jg.x(obVar4.b(), q7Var10);
                if (numX27 != null) {
                    throw new IllegalArgumentException(str);
                }
                f1VarA = g1.a(file19, strB27, q7Var10, str55, numX27.intValue());
                if (f1VarA != null) {
                    file21 = new File(file19, "mchost-core38-watcher-lifecycle.json");
                    if (file21.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK111115 = a4.a.k(s.f0.t(str58, "reviewed-core38-watcher-121-shutdown", "bridgeSha256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c").put(str63, f1VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111115, str24);
                    hg.l.H(file21, strK111115);
                }
                strB28 = obVar4.b();
                numX28 = jg.x(obVar4.b(), q7Var10);
                if (numX28 != null) {
                    throw new IllegalArgumentException(str);
                }
                d1VarC = e1.c(file19, strB28, q7Var10, str55, numX28.intValue());
                if (d1VarC != null) {
                    File file511114 = new File(file9.getParentFile(), "skeleton-server-config-directory-compatibility.json");
                    String strK111116 = a4.a.k(s.f0.t(str58, "reviewed-skeleton-101-server-config-directory", "bridgeSha256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a").put(str63, d1VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111116, str24);
                    hg.l.H(file511114, strK111116);
                }
                strB29 = obVar4.b();
                numX29 = jg.x(obVar4.b(), q7Var10);
                if (numX29 != null) {
                    throw new IllegalArgumentException(str);
                }
                s5VarB = t5.b(file19, strB29, q7Var10, str55, numX29.intValue());
                if (s5VarB != null) {
                    File file511115 = new File(file9.getParentFile(), "mana-optional-integration-compatibility.json");
                    String strK111117 = a4.a.k(s.f0.t(str58, "reviewed-mana-103-optional-provider-presence", "bridgeSha256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3").put(str63, s5VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111117, str24);
                    hg.l.H(file511115, strK111117);
                }
                strB30 = obVar4.b();
                numX30 = jg.x(obVar4.b(), q7Var10);
                if (numX30 != null) {
                    throw new IllegalArgumentException(str);
                }
                i5VarE = j5.e(file19, strB30, q7Var10, str55, numX30.intValue());
                if (i5VarE != null) {
                    File file511116 = new File(file9.getParentFile(), "jamlib-server-menu-compatibility.json");
                    String strK111118 = a4.a.k(s.f0.t(str58, "reviewed-jamlib-107-server-menu-linkage", "bridgeSha256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594").put(str63, i5VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111118, str24);
                    hg.l.H(file511116, strK111118);
                }
                strB31 = obVar4.b();
                numX31 = jg.x(obVar4.b(), q7Var10);
                if (numX31 != null) {
                    throw new IllegalArgumentException(str);
                }
                gjVarB = hj.b(file19, strB31, q7Var10, str55, numX31.intValue());
                if (gjVarB != null) {
                    File file511117 = new File(file9.getParentFile(), "server-player-selector-compatibility.json");
                    String strK111119 = a4.a.k(s.f0.t(str58, "reviewed-server-player-selector153", "bridgeSha256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784").put(str63, gjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK111119, str24);
                    hg.l.H(file511117, strK111119);
                }
                Object obj115 = mc.f4330a;
                strB32 = obVar4.b();
                numX32 = jg.x(obVar4.b(), q7Var10);
                if (numX32 != null) {
                    throw new IllegalArgumentException(str);
                }
                lcVarA = mc.a(file19, strB32, q7Var10, str55, numX32.intValue());
                if (lcVarA != null) {
                    File file511118 = new File(file9.getParentFile(), "optional-datapack-condition-compatibility.json");
                    str65 = str59;
                    String string1117 = s.f0.t(str58, "reviewed-optional-apotheosis-module-conditions", str57, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32").put(str61, lcVarA.c()).put("changedResources", lcVarA.a()).put("otherEntriesUnchanged", true).put(str65, lcVarA.b()).put(str62, true).put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string1117, str24);
                    hg.l.H(file511118, string1117);
                } else {
                    str65 = str59;
                }
                Set set8 = n0.f4367a;
                strB33 = obVar4.b();
                numX33 = jg.x(obVar4.b(), q7Var10);
                if (numX33 != null) {
                    throw new IllegalArgumentException(str);
                }
                m0VarA = n0.a(file19, strB33, q7Var10, str55, numX33.intValue());
                if (m0VarA != null) {
                    File file511119 = new File(file9.getParentFile(), "chunk-request-compatibility.json");
                    String strK2112 = a4.a.k(new JSONObject().put(str58, m0VarA.c()).put("bridgeSha256", m0VarA.a()).put(str63, m0VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2112, str24);
                    hg.l.H(file511119, strK2112);
                }
                file20 = new File(file19, "mchost-lifecycle-compatibility.json");
                if (file20.exists()) {
                    break;
                }
                throw new IllegalArgumentException("Reserved lifecycle metadata path already belongs to the archive");
            case 6:
                wb wbVar9 = nbVar2.D;
                tbVar3 = nbVar2.C;
                ag.h hVar12 = nbVar2.f4426f;
                file8 = nbVar2.f4425e;
                n6 n6Var9 = nbVar2.f4424d;
                String str90 = nbVar2.f4423c;
                q7 q7Var21 = nbVar2.f4422b;
                ob obVar10 = nbVar2.f4421a;
                n5.y(obj);
                file7 = file29;
                str12 = "normalInstaller";
                str = "Required value was null.";
                z6Var = z6Var;
                str72 = "toString(...)";
                hVar4 = hVar12;
                hVar8 = hVar8;
                wbVar2 = wbVar9;
                n6Var4 = n6Var9;
                str14 = str90;
                str11 = "runtimeCompatibilityCertified";
                mVar = mVar4;
                n6Var = n6Var6;
                obVar4 = obVar10;
                q7Var6 = q7Var21;
                str9 = "Check failed.";
                file9 = file7;
                sj.n(file9, file8, tbVar3.c(), new z3(10, hVar4));
                strB = obVar4.b();
                numX = jg.x(obVar4.b(), q7Var6);
                if (numX != null) {
                    throw new IllegalArgumentException(str);
                }
                q7Var7 = q7Var6;
                listA2 = ig.f3992a.a(file8, strB, q7Var7, str14, numX.intValue());
                zIsEmpty = listA2.isEmpty();
                str15 = "otherEntryPayloadsUnchanged";
                str16 = "changedAnnotations";
                str17 = "bytecodeChanged";
                str18 = "resultSha256";
                str19 = "originalSha256";
                str20 = "originalBackup";
                wb wbVar10 = wbVar2;
                str21 = "recipe";
                if (zIsEmpty) {
                    wf wfVar1113 = (wf) wf.m.E0(listA2);
                    File file311111 = new File(file8, "mchost-datapack-validator-compatibility.json");
                    str22 = str12;
                    str23 = str11;
                    String string1118 = new JSONObject().put(str22, true).put(str23, false).put("symlinkValidationPreserved", true).put("recipe", wfVar1113.f()).put("originalSha256", wfVar1113.d()).put("resultSha256", wfVar1113.g()).put("originalBackup", wfVar1113.c()).put("bytecodeChanged", true).put("changedAnnotations", 0).put("otherEntryPayloadsUnchanged", wfVar1113.e()).put("ownBridgeSha256", "1058aaa354417d915dd4804f62b4b028ce760c8c2d5f28ee1e7463fe4ae0841f").toString();
                    str24 = str72;
                    kotlin.jvm.internal.m.e(string1118, str24);
                    hg.l.H(file311111, string1118);
                } else {
                    str22 = str12;
                    str23 = str11;
                    str24 = str72;
                }
                strB2 = obVar4.b();
                numX2 = jg.x(obVar4.b(), q7Var7);
                if (numX2 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA3 = xh.f5301a.a(file8, strB2, q7Var7, str14, numX2.intValue());
                file10 = file8;
                str25 = str14;
                if (listA3.isEmpty()) {
                    File file311112 = new File(file10, "mchost-waila-client-plugin-compatibility.json");
                    JSONObject jSONObjectPut111111 = new JSONObject().put(str22, true).put(str23, false).put("serverGameplayClassesPreserved", true);
                    jSONArray11 = new JSONArray();
                    it8 = listA3.iterator();
                    while (it8.hasNext()) {
                        Iterator it1114 = it8;
                        wf wfVar1114 = (wf) it8.next();
                        jSONArray11.put(new JSONObject().put("recipe", wfVar1114.f()).put("originalSha256", wfVar1114.d()).put("resultSha256", wfVar1114.g()).put("originalBackup", wfVar1114.c()).put("bytecodeChanged", wfVar1114.f5212h).put("otherEntryPayloadsUnchanged", wfVar1114.e()));
                        str22 = str22;
                        it8 = it1114;
                        file10 = file10;
                    }
                    file11 = file10;
                    str26 = str22;
                    String string1119 = jSONObjectPut111111.put("repairs", jSONArray11).toString();
                    kotlin.jvm.internal.m.e(string1119, str24);
                    hg.l.H(file311112, string1119);
                } else {
                    file11 = file10;
                    str26 = str22;
                }
                Object obj116 = bh.f3315a;
                strB3 = obVar4.b();
                numX3 = jg.x(obVar4.b(), q7Var7);
                if (numX3 != null) {
                    throw new IllegalArgumentException(str);
                }
                file12 = file11;
                listA4 = bh.a(file12, strB3, q7Var7, str25, numX3.intValue());
                if (listA4.isEmpty()) {
                    File file311113 = new File(file12, "mchost-mainhttp-bootstrap-compatibility.json");
                    str27 = str26;
                    str29 = str23;
                    JSONObject jSONObjectPut111112 = new JSONObject().put(str27, true).put(str29, false).put("realProvidersAndActivationCallbacksPreserved", true);
                    jSONArray10 = new JSONArray();
                    it7 = listA4.iterator();
                    while (it7.hasNext()) {
                        wf wfVar1115 = (wf) it7.next();
                        File file311114 = file12;
                        String str71118 = str16;
                        jSONArray10.put(new JSONObject().put("recipe", wfVar1115.f()).put("originalSha256", wfVar1115.d()).put("resultSha256", wfVar1115.g()).put("originalBackup", wfVar1115.c()).put(str17, true).put(str71118, 0).put("otherEntryPayloadsUnchanged", wfVar1115.e()));
                        it7 = it7;
                        str17 = str17;
                        str16 = str71118;
                        file12 = file311114;
                    }
                    file13 = file12;
                    str28 = str16;
                    str30 = str17;
                    String string2118 = jSONObjectPut111112.put("repairs", jSONArray10).toString();
                    kotlin.jvm.internal.m.e(string2118, str24);
                    hg.l.H(file311113, string2118);
                } else {
                    file13 = file12;
                    str27 = str26;
                    str28 = str16;
                    str29 = str23;
                    str30 = "bytecodeChanged";
                }
                strB4 = obVar4.b();
                numX4 = jg.x(obVar4.b(), q7Var7);
                if (numX4 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA5 = hg.f3908a.a(file13, strB4, q7Var7, str25, numX4.intValue());
                file14 = file13;
                str31 = "allAuthorClassesUnchanged";
                if (listA5.isEmpty()) {
                    File file311115 = new File(file14, "mchost-client-render-mixin-role.json");
                    JSONObject jSONObjectPut111113 = new JSONObject().put(str27, true).put(str29, false).put("allAuthorClassesUnchanged", true).put("serverCommonMixinsPreserved", true);
                    jSONArray9 = new JSONArray();
                    it6 = listA5.iterator();
                    while (it6.hasNext()) {
                        Iterator it1115 = it6;
                        wf wfVar1116 = (wf) it6.next();
                        jSONArray9.put(new JSONObject().put("recipe", wfVar1116.f()).put("originalSha256", wfVar1116.d()).put("resultSha256", wfVar1116.g()).put("originalBackup", wfVar1116.c()).put(str30, wfVar1116.f5212h).put(str28, wfVar1116.f5211g).put("otherEntryPayloadsUnchanged", wfVar1116.e()));
                        str27 = str27;
                        it6 = it1115;
                        str29 = str29;
                        str31 = str31;
                    }
                    str32 = str31;
                    str33 = str27;
                    str34 = str29;
                    String string2119 = jSONObjectPut111113.put("repairs", jSONArray9).toString();
                    kotlin.jvm.internal.m.e(string2119, str24);
                    hg.l.H(file311115, string2119);
                } else {
                    str32 = "allAuthorClassesUnchanged";
                    str33 = str27;
                    str34 = str29;
                }
                hhVar = hh.f3909a;
                strB5 = obVar4.b();
                numX5 = jg.x(obVar4.b(), q7Var7);
                if (numX5 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA6 = hhVar.a(file14, strB5, q7Var7, str25, numX5.intValue());
                kgVar = kg.f4166a;
                strB6 = obVar4.b();
                numX6 = jg.x(obVar4.b(), q7Var7);
                if (numX6 != null) {
                    throw new IllegalArgumentException(str);
                }
                arrayListA0 = wf.m.A0(kgVar.a(file14, strB6, q7Var7, str25, numX6.intValue()), listA6);
                if (arrayListA0.isEmpty()) {
                    jSONArray8 = new JSONArray();
                    size3 = arrayListA0.size();
                    while (i14 < size3) {
                        gh ghVar6 = (gh) arrayListA0.get(i14);
                        jSONArray8.put(new JSONObject().put("recipe", ghVar6.e()).put("originalSha256", ghVar6.c()).put("resultSha256", ghVar6.f()).put("originalBackup", ghVar6.b()).put("changedEntries", new JSONArray((Collection) ghVar6.a())).put("otherEntryPayloadsUnchanged", ghVar6.d()).put("changedClasses", 0).put(str28, 0).put(str30, false).put(str32, true).put("allBiomeTagsUnchanged", true).put("allNestedProvidersUnchanged", true));
                        arrayListA0 = arrayListA0;
                        size3 = size3;
                    }
                    File file311116 = new File(file14, "mchost-passive-forge-data-compatibility.json");
                    str35 = str33;
                    str36 = str34;
                    String string21110 = new JSONObject().put(str35, true).put(str36, false).put("repairs", jSONArray8).toString();
                    kotlin.jvm.internal.m.e(string21110, str24);
                    hg.l.H(file311116, string21110);
                } else {
                    str35 = str33;
                    str36 = str34;
                }
                strB7 = obVar4.b();
                numX7 = jg.x(obVar4.b(), q7Var7);
                if (numX7 != null) {
                    throw new IllegalArgumentException(str);
                }
                listA7 = fh.f3717a.a(r7, strB7, q7Var7, str25, numX7.intValue());
                q7Var8 = q7Var7;
                str37 = str25;
                if (listA7.isEmpty()) {
                    File file328 = new File(file14, "mchost-neoforge-client-entrypoint-compatibility.json");
                    JSONObject jSONObjectPut111114 = new JSONObject().put(str35, true).put(str36, false).put("serverDataAndCodePreserved", true);
                    jSONArray7 = new JSONArray();
                    it5 = listA7.iterator();
                    while (it5.hasNext()) {
                        Iterator it1116 = it5;
                        wf wfVar1117 = (wf) it5.next();
                        jSONArray7.put(new JSONObject().put("recipe", wfVar1117.f()).put("originalSha256", wfVar1117.d()).put("resultSha256", wfVar1117.g()).put("originalBackup", wfVar1117.c()).put(str30, wfVar1117.f5212h).put(str28, wfVar1117.f5211g).put("otherEntryPayloadsUnchanged", wfVar1117.e()));
                        str35 = str35;
                        it5 = it1116;
                        str37 = str37;
                    }
                    str38 = str35;
                    str39 = str37;
                    String string21111 = jSONObjectPut111114.put("repairs", jSONArray7).toString();
                    kotlin.jvm.internal.m.e(string21111, str24);
                    hg.l.H(file328, string21111);
                } else {
                    str38 = str35;
                    str39 = str37;
                }
                strB8 = obVar4.b();
                numX8 = jg.x(obVar4.b(), q7Var8);
                if (numX8 != null) {
                    throw new IllegalArgumentException(str);
                }
                file15 = file14;
                str40 = str39;
                listD = e1.d(file15, strB8, q7Var8, str40, numX8.intValue());
                if (listD.isEmpty()) {
                    File file329 = new File(file15, "mchost-client-event-subscriber-compatibility.json");
                    String str71119 = str38;
                    str42 = str71119;
                    str67 = str36;
                    JSONObject jSONObjectPut111115 = new JSONObject().put(str71119, true).put(str67, false);
                    jSONArray6 = new JSONArray();
                    while (r32.hasNext()) {
                        String str711110 = str67;
                        jSONArray6.put(new JSONObject().put("recipe", wfVar6.f()).put("originalSha256", wfVar6.d()).put("resultSha256", wfVar6.g()).put("originalBackup", wfVar6.c()).put(str30, wfVar6.f5212h).put(str28, wfVar6.f5211g).put("otherEntryPayloadsUnchanged", wfVar6.e()));
                        file15 = file15;
                        str40 = str40;
                        str67 = str711110;
                    }
                    str36 = str67;
                    file16 = file15;
                    str41 = str40;
                    String string21112 = jSONObjectPut111115.put("repairs", jSONArray6).toString();
                    kotlin.jvm.internal.m.e(string21112, str24);
                    hg.l.H(file329, string21112);
                } else {
                    file16 = file15;
                    str41 = str40;
                    str42 = str38;
                }
                strB9 = obVar4.b();
                numX9 = jg.x(obVar4.b(), q7Var8);
                if (numX9 != null) {
                    throw new IllegalArgumentException(str);
                }
                file17 = file16;
                str43 = str41;
                listB = nh.b(file17, strB9, q7Var8, str43, numX9.intValue());
                if (listB.isEmpty()) {
                    File file4111110 = new File(file17, "mchost-scoreboard-lifecycle-compatibility.json");
                    JSONObject jSONObjectPut111116 = new JSONObject().put(str42, true).put(str36, false).put("ownBridgeSha256", "802a74ae8d64bbf8a6bf5db5597a1b3dd488cc293d11b04a96f525be58866f1a");
                    jSONArray5 = new JSONArray();
                    it4 = listB.iterator();
                    while (it4.hasNext()) {
                        Iterator it1117 = it4;
                        wf wfVar1118 = (wf) it4.next();
                        jSONArray5.put(new JSONObject().put("recipe", wfVar1118.f()).put("originalSha256", wfVar1118.d()).put("resultSha256", wfVar1118.g()).put("originalBackup", wfVar1118.c()).put(str30, wfVar1118.f5212h).put(str28, wfVar1118.f5211g).put("otherEntryPayloadsUnchanged", wfVar1118.e()));
                        file17 = file17;
                        it4 = it1117;
                        str43 = str43;
                    }
                    file18 = file17;
                    str44 = str43;
                    String string21113 = jSONObjectPut111116.put("repairs", jSONArray5).toString();
                    kotlin.jvm.internal.m.e(string21113, str24);
                    hg.l.H(file4111110, string21113);
                } else {
                    file18 = file17;
                    str44 = str43;
                }
                strB10 = obVar4.b();
                numX10 = jg.x(obVar4.b(), q7Var8);
                if (numX10 != null) {
                    throw new IllegalArgumentException(str);
                }
                file19 = file18;
                str45 = str44;
                listB2 = g1.b(file19, strB10, q7Var8, str45, numX10.intValue());
                if (listB2.isEmpty()) {
                    jSONArray3 = new JSONArray();
                    while (r32.hasNext()) {
                        String str711111 = str45;
                        q7 q7Var111 = q7Var8;
                        JSONObject jSONObjectPut111117 = new JSONObject().put("recipe", wfVar8.f()).put("originalSha256", wfVar8.d()).put(str18, wfVar8.g()).put(str20, wfVar8.c());
                        jSONArray4 = new JSONArray();
                        while (r37.hasNext()) {
                            jSONArray4.put(new JSONObject().put("classPath", vfVar.a()).put("originalClassSha256", vfVar.b()).put("patchClassSha256", vfVar.c()));
                            str20 = str20;
                            str18 = str18;
                        }
                        jSONArray3.put(jSONObjectPut111117.put("classPatches", jSONArray4).put("otherEntryPayloadsUnchanged", wfVar8.e()).put("changedMethodAnnotations", 1).put(str30, false).put("serverFireLogicRetained", true).put("wholeMixinMovedOrRemoved", false));
                        q7Var8 = q7Var111;
                        str45 = str711111;
                        str20 = str20;
                        str18 = str18;
                    }
                    str46 = str18;
                    str47 = str20;
                    q7Var9 = q7Var8;
                    str48 = str45;
                    File file4111111 = new File(file19, "mchost-client-method-role-compatibility.json");
                    str49 = str42;
                    str50 = str36;
                    String string21114 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray3).toString();
                    kotlin.jvm.internal.m.e(string21114, str24);
                    hg.l.H(file4111111, string21114);
                } else {
                    str46 = "resultSha256";
                    str47 = "originalBackup";
                    q7Var9 = q7Var8;
                    str48 = str45;
                    str49 = str42;
                    str50 = str36;
                }
                List list15 = gg.f3814a;
                strB11 = obVar4.b();
                q7Var10 = q7Var9;
                numX11 = jg.x(obVar4.b(), q7Var10);
                if (numX11 != null) {
                    throw new IllegalArgumentException(str);
                }
                str51 = str48;
                listA8 = gg.a(file19, strB11, q7Var10, str51, numX11.intValue());
                if (listA8.isEmpty()) {
                    jSONArray = new JSONArray();
                    it3 = listA8.iterator();
                    while (it3.hasNext()) {
                        eg egVar6 = (eg) it3.next();
                        Iterator it1118 = it3;
                        String str711112 = str51;
                        String str711113 = str19;
                        JSONObject jSONObjectPut111118 = new JSONObject().put(str21, egVar6.j()).put(str19, egVar6.g()).put(str46, egVar6.k()).put(str47, egVar6.e()).put("classPath", egVar6.d()).put("originalClassSha256", egVar6.f()).put("patchClassSha256", egVar6.i()).put(str15, egVar6.h());
                        jSONArray2 = new JSONArray();
                        String str711114 = str15;
                        arrayList2 = (ArrayList) egVar6.c();
                        size2 = arrayList2.size();
                        String str810 = str21;
                        i13 = 0;
                        while (i13 < size2) {
                            Object obj117 = arrayList2.get(i13);
                            i13++;
                            cg cgVar6 = (cg) obj117;
                            jSONArray2.put(new JSONObject().put("classPath", cgVar6.a()).put("originalClassSha256", cgVar6.b()).put("patchClassSha256", cgVar6.c()));
                            size2 = size2;
                            arrayList2 = arrayList2;
                        }
                        jSONArray.put(jSONObjectPut111118.put("classPatches", jSONArray2).put(str28, egVar6.b()).put(str30, egVar6.a()));
                        it3 = it1118;
                        str19 = str711113;
                        str51 = str711112;
                        str21 = str810;
                        str15 = str711114;
                    }
                    str52 = str19;
                    str53 = str21;
                    str54 = str51;
                    File file4111112 = new File(file19, "mchost-common-config-field-compatibility.json");
                    String string11110 = new JSONObject().put(str49, true).put(str50, false).put("repairs", jSONArray).toString();
                    kotlin.jvm.internal.m.e(string11110, str24);
                    hg.l.H(file4111112, string11110);
                } else {
                    str52 = "originalSha256";
                    str53 = "recipe";
                    str54 = str51;
                }
                strB12 = obVar4.b();
                numX12 = jg.x(obVar4.b(), q7Var10);
                if (numX12 != null) {
                    throw new IllegalArgumentException(str);
                }
                str55 = str54;
                rjVarD = sj.d(file19, strB12, q7Var10, str55, numX12.intValue());
                if (rjVarD != null) {
                    File file4111113 = new File(file19, "mchost-stacc-compatibility.json");
                    str57 = str52;
                    str58 = str53;
                    JSONObject jSONObjectPut111119 = s.f0.t(str58, "reviewed-stacc-153-original-field-annotation", str57, "12ba4a3f7b8ee695ca36b3e356d52c30ddba81e04609d86a178ff8583206e97f").put(str46, "e5413557dd885b90540e9993a5023cab2f05078731337ef9249969dd99ba7649");
                    String strA8 = rjVarD.a();
                    str59 = str47;
                    str56 = "changedClasses";
                    String strK2113 = a4.a.k(jSONObjectPut111119.put(str59, strA8).put("originalJarCount", rjVarD.b()).put("otherOriginalJarsUnchanged", true).put(str56, 1).put(str28, 1).put(str30, false), str49, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2113, str24);
                    hg.l.H(file4111113, strK2113);
                } else {
                    str56 = r12;
                    str57 = str52;
                    str58 = str53;
                    str59 = str47;
                }
                strB13 = obVar4.b();
                numX13 = jg.x(obVar4.b(), q7Var10);
                if (numX13 != null) {
                    throw new IllegalArgumentException(str);
                }
                uVarE = v.e(file19, strB13, q7Var10, str55, numX13.intValue());
                if (uVarE != null) {
                    File file4111114 = new File(file19, "mchost-besmirchment-compatibility.json");
                    str61 = str46;
                    str60 = "otherOriginalJarsUnchanged";
                    String string11111 = s.f0.t(str58, "author-besmirchment-1201-2-common-annotations", str57, "310887641b4a3bbef14b5f0cf5fe79f4cf5a5bc92177b75004a503537560be83").put(str61, "9397f5bbb6afccf2b1abb407e02c3b9b722c3feccdb4592f2163a6ffae6bb9c3").put(str59, uVarE.a()).put("originalJarCount", uVarE.b()).put(str60, true).put(str56, 13).put(str28, 14).put(str30, false).put(str49, true).put("authorCommit", "0160a86e8981736daaa8647ea501d2404d41fadf").put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string11111, str24);
                    hg.l.H(file4111114, string11111);
                } else {
                    str60 = r1;
                    str61 = str46;
                }
                LinkedHashMap linkedHashMap6 = wh.f5216a;
                strB14 = obVar4.b();
                numX14 = jg.x(obVar4.b(), q7Var10);
                if (numX14 != null) {
                    throw new IllegalArgumentException(str);
                }
                vhVarA = wh.a(file19, strB14, q7Var10, str55, numX14.intValue());
                if (vhVarA != null) {
                    File file4111115 = new File(file19, "mchost-truncated-directory-recovery.json");
                    JSONObject jSONObjectPut1111110 = new JSONObject().put(str58, vhVarA.c()).put(str57, vhVarA.b()).put(str61, vhVarA.d()).put(str59, vhVarA.a()).put("allEntryPayloadsUnchanged", true).put(str30, false).put(str60, true);
                    str62 = str49;
                    String strK2114 = a4.a.k(jSONObjectPut1111110, str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2114, str24);
                    hg.l.H(file4111115, strK2114);
                } else {
                    str62 = str49;
                }
                List list16 = o3.f4484a;
                strB15 = obVar4.b();
                numX15 = jg.x(obVar4.b(), q7Var10);
                if (numX15 != null) {
                    throw new IllegalArgumentException(str);
                }
                m3VarA = o3.a(file19, strB15, q7Var10, str55, numX15.intValue());
                if (m3VarA != null) {
                    File file4111116 = new File(file9.getParentFile(), "dedicated-server-compatibility.json");
                    str63 = "originalJarCount";
                    String strK2115 = a4.a.k(new JSONObject().put(str58, m3VarA.d()).put("originalModSha512", m3VarA.c()).put("bridgeSha256", m3VarA.a()).put(str63, m3VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2115, str24);
                    hg.l.H(file4111116, strK2115);
                } else {
                    str63 = r2;
                }
                strB16 = obVar4.b();
                numX16 = jg.x(obVar4.b(), q7Var10);
                if (numX16 != null) {
                    throw new IllegalArgumentException(str);
                }
                b1VarB = c1.b(file19, strB16, q7Var10, str55, numX16.intValue());
                if (b1VarB != null) {
                    File file4111117 = new File(file9.getParentFile(), "completeconfig-server-field-compatibility.json");
                    String strK3114 = a4.a.k(s.f0.t(str58, "reviewed-completeconfig-250-server-checkbox-field", "bridgeSha256", "48f8f909302b55998dd8086391163a24fe2e54ac20c9409f47b28d6d6b770ac8").put(str63, b1VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3114, str24);
                    hg.l.H(file4111117, strK3114);
                }
                strB17 = obVar4.b();
                numX17 = jg.x(obVar4.b(), q7Var10);
                if (numX17 != null) {
                    throw new IllegalArgumentException(str);
                }
                hiVarC = ii.c(file19, strB17, q7Var10, str55, numX17.intValue());
                if (hiVarC != null) {
                    File file4111118 = new File(file9.getParentFile(), "reviewed-ryo-023-unreachable-client-signatures.json");
                    String strK3115 = a4.a.k(s.f0.t(str58, "reviewed-ryo-023-unreachable-client-signatures", "bridgeSha256", "426c777b6611313e94253c5857fc9c68a105aa6246db2fe558a3dd30f083070f").put(str63, hiVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3115, str24);
                    hg.l.H(file4111118, strK3115);
                }
                strB18 = obVar4.b();
                numX18 = jg.x(obVar4.b(), q7Var10);
                if (numX18 != null) {
                    throw new IllegalArgumentException(str);
                }
                k3VarH = l3.h(file19, strB18, q7Var10, str55, numX18.intValue());
                if (k3VarH != null) {
                    File file4111119 = new File(file9.getParentFile(), "reviewed-dh-221-forge-server-listeners.json");
                    String strK3116 = a4.a.k(s.f0.t(str58, "reviewed-dh-221-forge-server-listeners", "bridgeSha256", "7d6d495c901135c5902dab5cd4aeb26b9e1104c8ac4de72ab2d3373c743fcbfd").put(str63, k3VarH.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3116, str24);
                    hg.l.H(file4111119, strK3116);
                }
                strB19 = obVar4.b();
                numX19 = jg.x(obVar4.b(), q7Var10);
                if (numX19 != null) {
                    throw new IllegalArgumentException(str);
                }
                i3VarC = j3.c(file19, strB19, q7Var10, str55, numX19.intValue());
                if (i3VarC != null) {
                    file25 = new File(file19, "mchost-dh210-compatibility.json");
                    if (file25.createNewFile()) {
                        throw new IllegalStateException(str9);
                    }
                    String strK3117 = a4.a.k(s.f0.t(str58, "reviewed-dh-210-forge-server-listeners", "bridgeSha256", "eecafe3f3c1bc570b8e43617becce542401b58bcc82d2df873617bad06e2064a").put(str63, i3VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3117, str24);
                    hg.l.H(file25, strK3117);
                }
                str64 = str9;
                strB20 = obVar4.b();
                numX20 = jg.x(obVar4.b(), q7Var10);
                if (numX20 != null) {
                    throw new IllegalArgumentException(str);
                }
                e0VarE = f0.e(file19, strB20, q7Var10, str55, numX20.intValue());
                if (e0VarE != null) {
                    File file5111110 = new File(file9.getParentFile(), "cbc-server-visual-compatibility.json");
                    String strK3118 = a4.a.k(s.f0.t(str58, "reviewed-cbc-510-server-visual-linkage", "bridgeSha256", "5cdcab040c361b2b444b791c1b65b1ee1c384b8c13b670a6a5406787ca1f8aab").put(str63, e0VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3118, str24);
                    hg.l.H(file5111110, strK3118);
                }
                strB21 = obVar4.b();
                numX21 = jg.x(obVar4.b(), q7Var10);
                if (numX21 != null) {
                    throw new IllegalArgumentException(str);
                }
                m5VarC = n5.c(file19, strB21, q7Var10, str55, numX21.intValue());
                if (m5VarC != null) {
                    File file5111111 = new File(file9.getParentFile(), "lan-client-methods-compatibility.json");
                    String strK3119 = a4.a.k(s.f0.t(str58, "reviewed-lan-176-client-method-linkage", "bridgeSha256", "6a928b49f58b434b69f01806260fa5a4579685310bc0280e9f6bd2f0292deeaa").put(str63, m5VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK3119, str24);
                    hg.l.H(file5111111, strK3119);
                }
                strB22 = obVar4.b();
                numX22 = jg.x(obVar4.b(), q7Var10);
                if (numX22 != null) {
                    throw new IllegalArgumentException(str);
                }
                z4VarG = a5.g(file19, strB22, q7Var10, str55, numX22.intValue());
                if (z4VarG != null) {
                    File file5111112 = new File(file9.getParentFile(), "forge-lan-client-methods-compatibility.json");
                    String strK1111110 = a4.a.k(s.f0.t(str58, "reviewed-forge-lan-176-client-method-linkage", "bridgeSha256", "2a62a4e04ec2fce6e8627cb6e5324fcae97cd157c060b5273299ef83ffc32e8f").put(str63, z4VarG.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111110, str24);
                    hg.l.H(file5111112, strK1111110);
                }
                strB23 = obVar4.b();
                numX23 = jg.x(obVar4.b(), q7Var10);
                if (numX23 != null) {
                    throw new IllegalArgumentException(str);
                }
                mjVarB = nj.b(file19, strB23, q7Var10, str55, numX23.intValue());
                if (mjVarB != null) {
                    File file5111113 = new File(file9.getParentFile(), "skeletal-server-render-compatibility.json");
                    String strK1111111 = a4.a.k(s.f0.t(str58, "reviewed-skeletal-133-server-render-role", "bridgeSha256", "15c346895352b5a7670954f1f6cd3287dff1662ce50c7c1be40adda9b5742dfe").put(str63, mjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111111, str24);
                    hg.l.H(file5111113, strK1111111);
                }
                strB24 = obVar4.b();
                numX24 = jg.x(obVar4.b(), q7Var10);
                if (numX24 != null) {
                    throw new IllegalArgumentException(str);
                }
                w5VarA = x5.a(file19, strB24, q7Var10, str55, numX24.intValue());
                if (w5VarA != null) {
                    file24 = new File(file19, "mchost-minemenu-keys-compatibility.json");
                    if (file24.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK1111112 = a4.a.k(s.f0.t(str58, "reviewed-minemenu-1123-client-key-reflection", "bridgeSha256", "aff86eb8c1945703a218303559f22df6f8bfda941ce5e0c4f4b25612bcaef72d").put(str63, w5VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111112, str24);
                    hg.l.H(file24, strK1111112);
                }
                strB25 = obVar4.b();
                numX25 = jg.x(obVar4.b(), q7Var10);
                if (numX25 != null) {
                    throw new IllegalArgumentException(str);
                }
                ocVarC = pc.c(file19, strB25, q7Var10, str55, numX25.intValue());
                if (ocVarC != null) {
                    file23 = new File(file19, "mchost-original-armor-contract.json");
                    if (file23.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK1111113 = a4.a.k(s.f0.t(str58, "reviewed-original-armor-name-contract", "bridgeSha256", "2801cf034884046d501f490d891e692032ee910324950df373ef749c78019ecb").put(str63, ocVarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111113, str24);
                    hg.l.H(file23, strK1111113);
                }
                strB26 = obVar4.b();
                numX26 = jg.x(obVar4.b(), q7Var10);
                if (numX26 != null) {
                    throw new IllegalArgumentException(str);
                }
                qcVarE = rc.e(file19, strB26, q7Var10, str55, numX26.intValue());
                if (qcVarE != null) {
                    file22 = new File(file19, "mchost-original-service-discovery.json");
                    if (file22.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK1111114 = a4.a.k(s.f0.t(str58, "reviewed-original-service-loader-choice", "bridgeSha256", "ed24b832683c24c9f6f60783c14992ba574f8d7ee139469a8c797eee0cb976da").put(str63, qcVarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111114, str24);
                    hg.l.H(file22, strK1111114);
                }
                strB27 = obVar4.b();
                numX27 = jg.x(obVar4.b(), q7Var10);
                if (numX27 != null) {
                    throw new IllegalArgumentException(str);
                }
                f1VarA = g1.a(file19, strB27, q7Var10, str55, numX27.intValue());
                if (f1VarA != null) {
                    file21 = new File(file19, "mchost-core38-watcher-lifecycle.json");
                    if (file21.createNewFile()) {
                        throw new IllegalStateException(str64);
                    }
                    String strK1111115 = a4.a.k(s.f0.t(str58, "reviewed-core38-watcher-121-shutdown", "bridgeSha256", "cbd0f5ed57321349b1e9d0517206dc89ee718c3f2ddc9223427f86c58e2eea4c").put(str63, f1VarA.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111115, str24);
                    hg.l.H(file21, strK1111115);
                }
                strB28 = obVar4.b();
                numX28 = jg.x(obVar4.b(), q7Var10);
                if (numX28 != null) {
                    throw new IllegalArgumentException(str);
                }
                d1VarC = e1.c(file19, strB28, q7Var10, str55, numX28.intValue());
                if (d1VarC != null) {
                    File file5111114 = new File(file9.getParentFile(), "skeleton-server-config-directory-compatibility.json");
                    String strK1111116 = a4.a.k(s.f0.t(str58, "reviewed-skeleton-101-server-config-directory", "bridgeSha256", "ce080e243cf8b518df5892899354096887d74883eb08bade9c6560123c57470a").put(str63, d1VarC.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111116, str24);
                    hg.l.H(file5111114, strK1111116);
                }
                strB29 = obVar4.b();
                numX29 = jg.x(obVar4.b(), q7Var10);
                if (numX29 != null) {
                    throw new IllegalArgumentException(str);
                }
                s5VarB = t5.b(file19, strB29, q7Var10, str55, numX29.intValue());
                if (s5VarB != null) {
                    File file5111115 = new File(file9.getParentFile(), "mana-optional-integration-compatibility.json");
                    String strK1111117 = a4.a.k(s.f0.t(str58, "reviewed-mana-103-optional-provider-presence", "bridgeSha256", "ccd7347003a958d6664cc9eada1dbf631be42c736bd47e2a051840b6990d13b3").put(str63, s5VarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111117, str24);
                    hg.l.H(file5111115, strK1111117);
                }
                strB30 = obVar4.b();
                numX30 = jg.x(obVar4.b(), q7Var10);
                if (numX30 != null) {
                    throw new IllegalArgumentException(str);
                }
                i5VarE = j5.e(file19, strB30, q7Var10, str55, numX30.intValue());
                if (i5VarE != null) {
                    File file5111116 = new File(file9.getParentFile(), "jamlib-server-menu-compatibility.json");
                    String strK1111118 = a4.a.k(s.f0.t(str58, "reviewed-jamlib-107-server-menu-linkage", "bridgeSha256", "ce81c92df3c695c2ec12da477700acbdd182979171bcdcba760801076738d594").put(str63, i5VarE.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111118, str24);
                    hg.l.H(file5111116, strK1111118);
                }
                strB31 = obVar4.b();
                numX31 = jg.x(obVar4.b(), q7Var10);
                if (numX31 != null) {
                    throw new IllegalArgumentException(str);
                }
                gjVarB = hj.b(file19, strB31, q7Var10, str55, numX31.intValue());
                if (gjVarB != null) {
                    File file5111117 = new File(file9.getParentFile(), "server-player-selector-compatibility.json");
                    String strK1111119 = a4.a.k(s.f0.t(str58, "reviewed-server-player-selector153", "bridgeSha256", "0f20fb35a35ff390d8863e2bc4b9903c88135a23417bb8ff67e60a170fb87784").put(str63, gjVarB.a()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK1111119, str24);
                    hg.l.H(file5111117, strK1111119);
                }
                Object obj118 = mc.f4330a;
                strB32 = obVar4.b();
                numX32 = jg.x(obVar4.b(), q7Var10);
                if (numX32 != null) {
                    throw new IllegalArgumentException(str);
                }
                lcVarA = mc.a(file19, strB32, q7Var10, str55, numX32.intValue());
                if (lcVarA != null) {
                    File file5111118 = new File(file9.getParentFile(), "optional-datapack-condition-compatibility.json");
                    str65 = str59;
                    String string11112 = s.f0.t(str58, "reviewed-optional-apotheosis-module-conditions", str57, "de4a9bd3270abd9f9fa8af179a496bfd87469b8c36d65149eae05c00e4f48c32").put(str61, lcVarA.c()).put("changedResources", lcVarA.a()).put("otherEntriesUnchanged", true).put(str65, lcVarA.b()).put(str62, true).put(str50, false).toString();
                    kotlin.jvm.internal.m.e(string11112, str24);
                    hg.l.H(file5111118, string11112);
                } else {
                    str65 = str59;
                }
                Set set9 = n0.f4367a;
                strB33 = obVar4.b();
                numX33 = jg.x(obVar4.b(), q7Var10);
                if (numX33 != null) {
                    throw new IllegalArgumentException(str);
                }
                m0VarA = n0.a(file19, strB33, q7Var10, str55, numX33.intValue());
                if (m0VarA != null) {
                    File file5111119 = new File(file9.getParentFile(), "chunk-request-compatibility.json");
                    String strK2116 = a4.a.k(new JSONObject().put(str58, m0VarA.c()).put("bridgeSha256", m0VarA.a()).put(str63, m0VarA.b()).put("originalJarsUnchanged", true), str62, true, str50, false);
                    kotlin.jvm.internal.m.e(strK2116, str24);
                    hg.l.H(file5111119, strK2116);
                }
                file20 = new File(file19, "mchost-lifecycle-compatibility.json");
                if (file20.exists()) {
                    break;
                }
                throw new IllegalArgumentException("Reserved lifecycle metadata path already belongs to the archive");
            case 7:
                boolean z8 = nbVar2.K;
                ag.h hVar13 = nbVar2.f4426f;
                file19 = nbVar2.f4425e;
                n6 n6Var10 = nbVar2.f4424d;
                String str91 = nbVar2.f4423c;
                q7Var10 = nbVar2.f4422b;
                ob obVar11 = nbVar2.f4421a;
                n5.y(obj);
                str = "Required value was null.";
                mVar = mVar4;
                n6Var = n6Var6;
                z6Var = z6Var;
                str24 = "toString(...)";
                hVar8 = hVar8;
                n6Var5 = n6Var10;
                hVar5 = hVar13;
                str50 = "runtimeCompatibilityCertified";
                aVar2 = aVar5;
                str66 = str91;
                obVar5 = obVar11;
                str62 = "normalInstaller";
                z2 = z8;
                if (q7Var10 == q7.f4674c) {
                    File file611 = file19;
                    aVar3 = aVar2;
                    file26 = file611;
                    hVar6 = hVar8;
                    if (q7Var10 == q7.f4675d) {
                        hfVar = new hf(z6Var);
                        strB35 = obVar5.b();
                        r2Var = new r2(hVar6, str66, null, 2);
                        nbVar2.f4421a = obVar5;
                        nbVar2.f4422b = q7Var10;
                        nbVar2.f4423c = str66;
                        nbVar2.f4424d = n6Var5;
                        nbVar2.f4425e = file26;
                        nbVar2.f4426f = hVar5;
                        nbVar2.C = null;
                        nbVar2.D = null;
                        nbVar2.E = null;
                        nbVar2.F = null;
                        nbVar2.G = null;
                        nbVar2.H = null;
                        nbVar2.K = z2;
                        nbVar2.L = 9;
                        if (hfVar.a(file26, strB35, str66, r2Var, nbVar2) == aVar3) {
                            return aVar3;
                        }
                    } else {
                        eVarL = we.m.l(mVar);
                        strB34 = obVar5.b();
                        nbVar2.f4421a = obVar5;
                        nbVar2.f4422b = q7Var10;
                        nbVar2.f4423c = str66;
                        nbVar2.f4424d = n6Var5;
                        nbVar2.f4425e = file26;
                        nbVar2.f4426f = hVar5;
                        str68 = null;
                        nbVar2.C = null;
                        nbVar2.D = null;
                        nbVar2.E = null;
                        nbVar2.F = null;
                        nbVar2.G = null;
                        nbVar2.H = null;
                        nbVar2.K = z2;
                        nbVar2.L = 10;
                        bh.e eVar2 = ug.p0.f33590a;
                        q7Var11 = q7Var10;
                        if (ug.e0.P(bh.d.f2868b, new gc(eVarL, q7Var11, strB34, str66, false, file26, null), nbVar2) == aVar3) {
                            return aVar3;
                        }
                        file27 = file26;
                        str69 = str66;
                        hVar7 = hVar5;
                        q7Var12 = q7Var11;
                    }
                    String str811 = n6Var.b().f3176b;
                    if (kotlin.jvm.internal.m.a(n6Var.b().f3175a, "SHA-512")) {
                        str71 = str68;
                    } else {
                        str71 = str68;
                    }
                    strB37 = obVar5.b();
                    numX34 = jg.x(obVar5.b(), q7Var12);
                    if (numX34 != null) {
                        throw new IllegalArgumentException(str);
                    }
                    shVarC = th.c(file27, str71, strB37, q7Var12, str69, numX34.intValue(), new z3(11, hVar7));
                    file28 = file27;
                    if (shVarC != null) {
                        File file612 = new File(file28, "mchost-supplied-world-provenance.json");
                        String strK220 = a4.a.k(new JSONObject().put(str62, true).put("format", "CONFIG_WORLD_TEMPLATES_SINGLE_REVIEWED").put("archiveSha512", n6Var.b().f3176b).put("filesImported", shVarC.c()).put("bytesImported", shVarC.a()).put("source", shVarC.d()).put("destination", shVarC.b()).put("sourceWorldPreserved", true).put("completeAuthorWorldImported", true).put("markerFabricated", false), "authorGuardModified", false, str50, false);
                        kotlin.jvm.internal.m.e(strK220, str24);
                        hg.l.H(file612, strK220);
                    }
                    return new we(file28, n6Var5);
                }
                feVarJ = we.m.j(mVar);
                strB36 = obVar5.b();
                aVar4 = aVar2;
                r2Var2 = new r2(hVar8, str66, null, 1);
                nbVar2.f4421a = obVar5;
                nbVar2.f4422b = q7Var10;
                nbVar2.f4423c = str66;
                nbVar2.f4424d = n6Var5;
                nbVar2.f4425e = file19;
                nbVar2.f4426f = hVar5;
                nbVar2.C = null;
                nbVar2.D = null;
                nbVar2.E = null;
                nbVar2.F = null;
                nbVar2.G = null;
                nbVar2.H = null;
                nbVar2.K = z2;
                nbVar2.L = 8;
                file26 = file19;
                if (feVarJ.d(file26, strB36, str66, r2Var2, nbVar2) == aVar4) {
                    return aVar4;
                }
                str70 = str66;
                q7Var13 = q7Var10;
                hVar7 = hVar5;
                file27 = file26;
                str69 = str70;
                q7Var12 = q7Var13;
                str68 = null;
                String str812 = n6Var.b().f3176b;
                if (kotlin.jvm.internal.m.a(n6Var.b().f3175a, "SHA-512")) {
                    str71 = str68;
                } else {
                    str71 = str68;
                }
                strB37 = obVar5.b();
                numX34 = jg.x(obVar5.b(), q7Var12);
                if (numX34 != null) {
                    throw new IllegalArgumentException(str);
                }
                shVarC = th.c(file27, str71, strB37, q7Var12, str69, numX34.intValue(), new z3(11, hVar7));
                file28 = file27;
                if (shVarC != null) {
                    File file613 = new File(file28, "mchost-supplied-world-provenance.json");
                    String strK221 = a4.a.k(new JSONObject().put(str62, true).put("format", "CONFIG_WORLD_TEMPLATES_SINGLE_REVIEWED").put("archiveSha512", n6Var.b().f3176b).put("filesImported", shVarC.c()).put("bytesImported", shVarC.a()).put("source", shVarC.d()).put("destination", shVarC.b()).put("sourceWorldPreserved", true).put("completeAuthorWorldImported", true).put("markerFabricated", false), "authorGuardModified", false, str50, false);
                    kotlin.jvm.internal.m.e(strK221, str24);
                    hg.l.H(file613, strK221);
                }
                return new we(file28, n6Var5);
            case 8:
            case 9:
                hVar7 = nbVar2.f4426f;
                file26 = nbVar2.f4425e;
                n6 n6Var11 = nbVar2.f4424d;
                str70 = nbVar2.f4423c;
                q7Var13 = nbVar2.f4422b;
                obVar5 = nbVar2.f4421a;
                n5.y(obj);
                n6Var5 = n6Var11;
                str24 = "toString(...)";
                str62 = "normalInstaller";
                str50 = "runtimeCompatibilityCertified";
                str = "Required value was null.";
                n6Var = n6Var6;
                file27 = file26;
                str69 = str70;
                q7Var12 = q7Var13;
                str68 = null;
                String str813 = n6Var.b().f3176b;
                if (kotlin.jvm.internal.m.a(n6Var.b().f3175a, "SHA-512")) {
                    str71 = str68;
                } else {
                    str71 = str68;
                }
                strB37 = obVar5.b();
                numX34 = jg.x(obVar5.b(), q7Var12);
                if (numX34 != null) {
                    throw new IllegalArgumentException(str);
                }
                shVarC = th.c(file27, str71, strB37, q7Var12, str69, numX34.intValue(), new z3(11, hVar7));
                file28 = file27;
                if (shVarC != null) {
                    File file614 = new File(file28, "mchost-supplied-world-provenance.json");
                    String strK222 = a4.a.k(new JSONObject().put(str62, true).put("format", "CONFIG_WORLD_TEMPLATES_SINGLE_REVIEWED").put("archiveSha512", n6Var.b().f3176b).put("filesImported", shVarC.c()).put("bytesImported", shVarC.a()).put("source", shVarC.d()).put("destination", shVarC.b()).put("sourceWorldPreserved", true).put("completeAuthorWorldImported", true).put("markerFabricated", false), "authorGuardModified", false, str50, false);
                    kotlin.jvm.internal.m.e(strK222, str24);
                    hg.l.H(file614, strK222);
                }
                return new we(file28, n6Var5);
            case 10:
                hVar7 = nbVar2.f4426f;
                File file71 = nbVar2.f4425e;
                n6 n6Var12 = nbVar2.f4424d;
                String str92 = nbVar2.f4423c;
                q7Var13 = nbVar2.f4422b;
                obVar5 = nbVar2.f4421a;
                n5.y(obj);
                n6Var5 = n6Var12;
                str24 = "toString(...)";
                file27 = file71;
                str62 = "normalInstaller";
                str50 = "runtimeCompatibilityCertified";
                str = "Required value was null.";
                str69 = str92;
                n6Var = n6Var6;
                q7Var12 = q7Var13;
                str68 = null;
                String str814 = n6Var.b().f3176b;
                if (kotlin.jvm.internal.m.a(n6Var.b().f3175a, "SHA-512")) {
                    str71 = str68;
                } else {
                    str71 = str68;
                }
                strB37 = obVar5.b();
                numX34 = jg.x(obVar5.b(), q7Var12);
                if (numX34 != null) {
                    throw new IllegalArgumentException(str);
                }
                shVarC = th.c(file27, str71, strB37, q7Var12, str69, numX34.intValue(), new z3(11, hVar7));
                file28 = file27;
                if (shVarC != null) {
                    File file615 = new File(file28, "mchost-supplied-world-provenance.json");
                    String strK223 = a4.a.k(new JSONObject().put(str62, true).put("format", "CONFIG_WORLD_TEMPLATES_SINGLE_REVIEWED").put("archiveSha512", n6Var.b().f3176b).put("filesImported", shVarC.c()).put("bytesImported", shVarC.a()).put("source", shVarC.d()).put("destination", shVarC.b()).put("sourceWorldPreserved", true).put("completeAuthorWorldImported", true).put("markerFabricated", false), "authorGuardModified", false, str50, false);
                    kotlin.jvm.internal.m.e(strK223, str24);
                    hg.l.H(file615, strK223);
                }
                return new we(file28, n6Var5);
            default:
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
