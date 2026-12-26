package x9;

import android.content.ContentValues;
import android.database.Cursor;
import android.database.sqlite.SQLiteException;
import android.util.Log;
import com.google.android.gms.internal.ads.xs;
import com.google.android.gms.internal.measurement.b8;
import com.google.android.gms.internal.measurement.ba;
import com.google.android.gms.internal.measurement.c8;
import com.google.android.gms.internal.measurement.fa;
import com.google.android.gms.internal.measurement.g9;
import com.google.android.gms.internal.measurement.h8;
import com.google.android.gms.internal.measurement.i8;
import com.google.android.gms.internal.measurement.m9;
import com.google.android.gms.internal.measurement.o9;
import com.google.android.gms.internal.measurement.y9;
import com.google.android.gms.internal.measurement.z9;
import java.io.IOException;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class c extends u3 {
    public Long C;
    public Long D;

    /* JADX INFO: renamed from: d, reason: collision with root package name */
    public String f35398d;

    /* JADX INFO: renamed from: e, reason: collision with root package name */
    public HashSet f35399e;

    /* JADX INFO: renamed from: f, reason: collision with root package name */
    public q.e f35400f;

    /* JADX WARN: Code duplicated, block: B:102:0x0242 A[LOOP:20: B:85:0x01f2->B:102:0x0242, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:117:0x0274  */
    /* JADX WARN: Code duplicated, block: B:121:0x027e  */
    /* JADX WARN: Code duplicated, block: B:123:0x0289  */
    /* JADX WARN: Code duplicated, block: B:125:0x0294  */
    /* JADX WARN: Code duplicated, block: B:131:0x02c2 A[Catch: all -> 0x02dd, SQLiteException -> 0x02df, LOOP:11: B:131:0x02c2->B:568:?, LOOP_START, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:129:0x02bc, B:131:0x02c2, B:133:0x02d3, B:139:0x02e1, B:142:0x02f6), top: B:478:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:133:0x02d3 A[Catch: all -> 0x02dd, SQLiteException -> 0x02df, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:129:0x02bc, B:131:0x02c2, B:133:0x02d3, B:139:0x02e1, B:142:0x02f6), top: B:478:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:142:0x02f6 A[Catch: all -> 0x02dd, SQLiteException -> 0x02df, TRY_ENTER, TRY_LEAVE, TryCatch #4 {SQLiteException -> 0x02df, blocks: (B:129:0x02bc, B:131:0x02c2, B:133:0x02d3, B:139:0x02e1, B:142:0x02f6), top: B:478:0x02bc }] */
    /* JADX WARN: Code duplicated, block: B:159:0x0335  */
    /* JADX WARN: Code duplicated, block: B:162:0x0343  */
    /* JADX WARN: Code duplicated, block: B:164:0x035a  */
    /* JADX WARN: Code duplicated, block: B:190:0x0455  */
    /* JADX WARN: Code duplicated, block: B:194:0x0466  */
    /* JADX WARN: Code duplicated, block: B:196:0x0486  */
    /* JADX WARN: Code duplicated, block: B:202:0x049d  */
    /* JADX WARN: Code duplicated, block: B:206:0x04b9  */
    /* JADX WARN: Code duplicated, block: B:207:0x04c2  */
    /* JADX WARN: Code duplicated, block: B:211:0x04d0  */
    /* JADX WARN: Code duplicated, block: B:217:0x04e7  */
    /* JADX WARN: Code duplicated, block: B:223:0x051d  */
    /* JADX WARN: Code duplicated, block: B:226:0x0526  */
    /* JADX WARN: Code duplicated, block: B:228:0x0532  */
    /* JADX WARN: Code duplicated, block: B:230:0x0554  */
    /* JADX WARN: Code duplicated, block: B:231:0x0558  */
    /* JADX WARN: Code duplicated, block: B:236:0x0571 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:247:0x0590  */
    /* JADX WARN: Code duplicated, block: B:249:0x05ac  */
    /* JADX WARN: Code duplicated, block: B:252:0x05be  */
    /* JADX WARN: Code duplicated, block: B:255:0x05cb  */
    /* JADX WARN: Code duplicated, block: B:262:0x060d  */
    /* JADX WARN: Code duplicated, block: B:265:0x0621  */
    /* JADX WARN: Code duplicated, block: B:271:0x0654  */
    /* JADX WARN: Code duplicated, block: B:275:0x0695  */
    /* JADX WARN: Code duplicated, block: B:282:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:288:0x06cc  */
    /* JADX WARN: Code duplicated, block: B:299:0x06f9 A[LOOP:3: B:276:0x0697->B:299:0x06f9, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:300:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:315:0x072c  */
    /* JADX WARN: Code duplicated, block: B:320:0x0737  */
    /* JADX WARN: Code duplicated, block: B:322:0x073b  */
    /* JADX WARN: Code duplicated, block: B:326:0x074d  */
    /* JADX WARN: Code duplicated, block: B:332:0x077c  */
    /* JADX WARN: Code duplicated, block: B:334:0x07a7  */
    /* JADX WARN: Code duplicated, block: B:336:0x07ae  */
    /* JADX WARN: Code duplicated, block: B:339:0x07bf A[LOOP:5: B:330:0x0776->B:339:0x07bf, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:343:0x07d9  */
    /* JADX WARN: Code duplicated, block: B:346:0x07e6  */
    /* JADX WARN: Code duplicated, block: B:349:0x07ee  */
    /* JADX WARN: Code duplicated, block: B:352:0x07fd  */
    /* JADX WARN: Code duplicated, block: B:354:0x0810  */
    /* JADX WARN: Code duplicated, block: B:358:0x084b  */
    /* JADX WARN: Code duplicated, block: B:365:0x0873  */
    /* JADX WARN: Code duplicated, block: B:371:0x0884  */
    /* JADX WARN: Code duplicated, block: B:382:0x08b3 A[LOOP:7: B:359:0x084d->B:382:0x08b3, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:385:0x08ba  */
    /* JADX WARN: Code duplicated, block: B:400:0x08ee  */
    /* JADX WARN: Code duplicated, block: B:404:0x08f8  */
    /* JADX WARN: Code duplicated, block: B:406:0x08fc  */
    /* JADX WARN: Code duplicated, block: B:410:0x090c  */
    /* JADX WARN: Code duplicated, block: B:414:0x092d  */
    /* JADX WARN: Code duplicated, block: B:417:0x093e  */
    /* JADX WARN: Code duplicated, block: B:419:0x0955  */
    /* JADX WARN: Code duplicated, block: B:421:0x0963  */
    /* JADX WARN: Code duplicated, block: B:423:0x096e  */
    /* JADX WARN: Code duplicated, block: B:425:0x0999  */
    /* JADX WARN: Code duplicated, block: B:428:0x09a3  */
    /* JADX WARN: Code duplicated, block: B:441:0x0a0e  */
    /* JADX WARN: Code duplicated, block: B:442:0x0a17  */
    /* JADX WARN: Code duplicated, block: B:446:0x0a2a A[PHI: r16 r20 r21
      0x0a2a: PHI (r16v2 java.util.Map) = (r16v3 java.util.Map), (r16v4 java.util.Map) binds: [B:445:0x0a28, B:443:0x0a18] A[DONT_GENERATE, DONT_INLINE]
      0x0a2a: PHI (r20v5 q.u) = (r20v6 q.u), (r2v41 q.u) binds: [B:445:0x0a28, B:443:0x0a18] A[DONT_GENERATE, DONT_INLINE]
      0x0a2a: PHI (r21v20 java.util.Iterator) = (r21v21 java.util.Iterator), (r3v56 java.util.Iterator) binds: [B:445:0x0a28, B:443:0x0a18] A[DONT_GENERATE, DONT_INLINE]] */
    /* JADX WARN: Code duplicated, block: B:451:0x0a53  */
    /* JADX WARN: Code duplicated, block: B:464:0x0ad9  */
    /* JADX WARN: Code duplicated, block: B:467:0x0ae1  */
    /* JADX WARN: Code duplicated, block: B:536:0x062f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:537:0x0646 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:539:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:540:0x061b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:542:0x06f4 A[EDGE_INSN: B:542:0x06f4->B:298:0x06f4 BREAK  A[LOOP:3: B:276:0x0697->B:299:0x06f9], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:543:0x076b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:544:0x075f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:548:0x07cc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:549:0x07d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:553:0x08ae A[EDGE_INSN: B:553:0x08ae->B:381:0x08ae BREAK  A[LOOP:7: B:359:0x084d->B:382:0x08b3], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:554:0x091e A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:556:0x0a2f A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:557:0x0a22 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:558:0x09fa A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:562:0x0aaf A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:564:0x0a4d A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:571:0x04a9 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:573:0x0497 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:576:0x04f3 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:579:0x04e1 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:587:0x05d2 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:590:0x0360 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:604:0x023e A[EDGE_INSN: B:604:0x023e->B:101:0x023e BREAK  A[LOOP:20: B:85:0x01f2->B:102:0x0242], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:64:0x018e  */
    /* JADX WARN: Code duplicated, block: B:67:0x0195  */
    /* JADX WARN: Code duplicated, block: B:74:0x01d1 A[Catch: all -> 0x01dd, SQLiteException -> 0x01e0, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x01e0, blocks: (B:72:0x01cb, B:74:0x01d1, B:83:0x01eb), top: B:476:0x01cb }] */
    /* JADX WARN: Code duplicated, block: B:83:0x01eb A[Catch: all -> 0x01dd, SQLiteException -> 0x01e0, TRY_ENTER, TRY_LEAVE, TryCatch #3 {SQLiteException -> 0x01e0, blocks: (B:72:0x01cb, B:74:0x01d1, B:83:0x01eb), top: B:476:0x01cb }] */
    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v202 */
    /* JADX WARN: Type inference failed for: r0v203 */
    /* JADX WARN: Type inference failed for: r0v31, types: [q.e, q.u] */
    /* JADX WARN: Type inference failed for: r0v37, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v38 */
    /* JADX WARN: Type inference failed for: r0v39, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r0v40 */
    /* JADX WARN: Type inference failed for: r0v41 */
    /* JADX WARN: Type inference failed for: r0v50 */
    /* JADX WARN: Type inference failed for: r0v51 */
    /* JADX WARN: Type inference failed for: r0v53, types: [java.util.Map] */
    /* JADX WARN: Type inference failed for: r10v6, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r12v20, types: [q.e, q.u] */
    /* JADX WARN: Type inference failed for: r17v1 */
    /* JADX WARN: Type inference failed for: r17v2, types: [x9.j1] */
    /* JADX WARN: Type inference failed for: r17v21 */
    /* JADX WARN: Type inference failed for: r17v22 */
    /* JADX WARN: Type inference failed for: r17v23 */
    /* JADX WARN: Type inference failed for: r17v24, types: [x9.j1] */
    /* JADX WARN: Type inference failed for: r17v30 */
    /* JADX WARN: Type inference failed for: r17v31 */
    /* JADX WARN: Type inference failed for: r17v5 */
    /* JADX WARN: Type inference failed for: r17v6 */
    /* JADX WARN: Type inference failed for: r17v8 */
    /* JADX WARN: Type inference failed for: r18v11 */
    /* JADX WARN: Type inference failed for: r18v12 */
    /* JADX WARN: Type inference failed for: r18v13 */
    /* JADX WARN: Type inference failed for: r18v14 */
    /* JADX WARN: Type inference failed for: r18v16 */
    /* JADX WARN: Type inference failed for: r18v17 */
    /* JADX WARN: Type inference failed for: r18v18 */
    /* JADX WARN: Type inference failed for: r18v19 */
    /* JADX WARN: Type inference failed for: r18v20, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r18v24 */
    /* JADX WARN: Type inference failed for: r18v25 */
    /* JADX WARN: Type inference failed for: r18v26 */
    /* JADX WARN: Type inference failed for: r18v27 */
    /* JADX WARN: Type inference failed for: r18v28 */
    /* JADX WARN: Type inference failed for: r21v0 */
    /* JADX WARN: Type inference failed for: r21v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r21v30 */
    /* JADX WARN: Type inference failed for: r2v68 */
    /* JADX WARN: Type inference failed for: r2v69, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r2v70 */
    /* JADX WARN: Type inference failed for: r3v69, types: [com.google.android.gms.internal.ads.xs] */
    /* JADX WARN: Type inference failed for: r3v83, types: [com.google.android.gms.internal.ads.xs] */
    /* JADX WARN: Type inference failed for: r42v0, types: [java.lang.Object, java.util.List] */
    /* JADX WARN: Type inference failed for: r42v10 */
    /* JADX WARN: Type inference failed for: r42v11, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r42v12 */
    /* JADX WARN: Type inference failed for: r42v13 */
    /* JADX WARN: Type inference failed for: r42v14 */
    /* JADX WARN: Type inference failed for: r42v15 */
    /* JADX WARN: Type inference failed for: r42v16, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r42v17 */
    /* JADX WARN: Type inference failed for: r42v18 */
    /* JADX WARN: Type inference failed for: r42v19 */
    /* JADX WARN: Type inference failed for: r42v2 */
    /* JADX WARN: Type inference failed for: r42v20 */
    /* JADX WARN: Type inference failed for: r42v21 */
    /* JADX WARN: Type inference failed for: r42v22 */
    /* JADX WARN: Type inference failed for: r42v23 */
    /* JADX WARN: Type inference failed for: r42v24 */
    /* JADX WARN: Type inference failed for: r42v25 */
    /* JADX WARN: Type inference failed for: r42v26 */
    /* JADX WARN: Type inference failed for: r42v27 */
    /* JADX WARN: Type inference failed for: r42v28 */
    /* JADX WARN: Type inference failed for: r42v29 */
    /* JADX WARN: Type inference failed for: r42v3 */
    /* JADX WARN: Type inference failed for: r42v30 */
    /* JADX WARN: Type inference failed for: r42v31 */
    /* JADX WARN: Type inference failed for: r42v32 */
    /* JADX WARN: Type inference failed for: r42v33 */
    /* JADX WARN: Type inference failed for: r42v4 */
    /* JADX WARN: Type inference failed for: r42v5 */
    /* JADX WARN: Type inference failed for: r42v6 */
    /* JADX WARN: Type inference failed for: r42v7 */
    /* JADX WARN: Type inference failed for: r42v8 */
    /* JADX WARN: Type inference failed for: r42v9 */
    /* JADX WARN: Type inference failed for: r4v31, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v32 */
    /* JADX WARN: Type inference failed for: r4v33 */
    /* JADX WARN: Type inference failed for: r4v34, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r4v36 */
    /* JADX WARN: Type inference failed for: r4v49 */
    /* JADX WARN: Type inference failed for: r5v1, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v34 */
    /* JADX WARN: Type inference failed for: r5v35 */
    /* JADX WARN: Type inference failed for: r5v36 */
    /* JADX WARN: Type inference failed for: r5v37, types: [java.lang.String] */
    /* JADX WARN: Type inference failed for: r5v39 */
    /* JADX WARN: Type inference failed for: r5v40 */
    /* JADX WARN: Type inference failed for: r5v41 */
    /* JADX WARN: Type inference failed for: r5v53 */
    /* JADX WARN: Type inference failed for: r5v54 */
    /* JADX WARN: Type inference failed for: r5v55 */
    /* JADX WARN: Type inference failed for: r5v56 */
    /* JADX WARN: Type inference failed for: r5v57 */
    /* JADX WARN: Type inference failed for: r5v58 */
    /* JADX WARN: Type inference failed for: r5v59 */
    /* JADX WARN: Type inference failed for: r7v13 */
    /* JADX WARN: Type inference failed for: r7v14, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v15 */
    /* JADX WARN: Type inference failed for: r7v58 */
    /* JADX WARN: Type inference failed for: r7v59, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v60 */
    /* JADX WARN: Type inference failed for: r7v61 */
    /* JADX WARN: Type inference failed for: r7v64 */
    /* JADX WARN: Type inference failed for: r7v65 */
    /* JADX WARN: Type inference failed for: r7v66, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v67, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v68, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v69 */
    /* JADX WARN: Type inference failed for: r7v70 */
    /* JADX WARN: Type inference failed for: r7v71 */
    /* JADX WARN: Type inference failed for: r7v72 */
    /* JADX WARN: Type inference failed for: r7v73, types: [android.database.Cursor] */
    /* JADX WARN: Type inference failed for: r7v75 */
    /* JADX WARN: Type inference failed for: r7v80 */
    /* JADX WARN: Type inference failed for: r7v81 */
    /* JADX WARN: Unreachable blocks removed: 1, instructions: 1 */
    /* JADX WARN: Unreachable blocks removed: 2, instructions: 2 */
    public final ArrayList B(String str, List list, List list2, Long l10, Long l11, boolean z2) throws Throwable {
        boolean z8;
        boolean z10;
        String str2;
        Map map;
        Object obj;
        ?? r7;
        Cursor cursorQuery;
        ?? r17;
        String str3;
        Object obj2;
        ?? r21;
        Map map2;
        String str4;
        j1 j1Var;
        Map map3;
        Map map4;
        Map map5;
        String str5;
        z9 z9Var;
        BitSet bitSet;
        BitSet bitSet2;
        q.e eVar;
        z9 z9Var2;
        q.e eVar2;
        List<c8> list3;
        long jLongValue;
        Integer numValueOf;
        int i4;
        boolean z11;
        Iterator it;
        ba baVar;
        Long lValueOf;
        m mVarG0;
        String str6;
        ?? eVar3;
        ?? r10;
        Cursor cursorRawQuery;
        ?? r11;
        q.e eVar4;
        Iterator it2;
        Integer num;
        z9 z9Var3;
        List list4;
        ?? r18;
        Iterator it3;
        j1 j1Var2;
        Integer numValueOf2;
        List arrayList;
        String str7;
        ArrayList arrayList2;
        m mVarG1;
        j1 j1Var3;
        String str8;
        ContentValues contentValues;
        Iterator it4;
        q.u uVar;
        String strV;
        Map map6;
        Iterator it5;
        Iterator it6;
        q.u uVar2;
        Integer num2;
        int iIntValue;
        Iterator it7;
        boolean zB;
        q.u uVar3;
        Map map7;
        i8 i8Var;
        Integer numValueOf3;
        b bVar;
        int i10;
        Integer numValueOf4;
        j1 j1Var4;
        String str9;
        q.e eVar5;
        Cursor cursor;
        j1 j1Var5;
        String str10;
        Cursor cursorQuery2;
        Integer numValueOf5;
        List list5;
        List arrayList3;
        rc.g gVar;
        ?? eVar6;
        o9 o9VarA;
        r rVarJ0;
        long j;
        String strY;
        Map map8;
        int iIntValue2;
        Iterator it8;
        boolean zA;
        Map map9;
        rc.g gVar2;
        Integer num3;
        b bVar2;
        int iU;
        h4 h4Var;
        boolean z12;
        String str11;
        q.e eVar7;
        ?? r12;
        String str12;
        ?? r13;
        ?? r42;
        ?? r43;
        ?? Query;
        ?? r44;
        ?? r45;
        ?? r46;
        ?? r47;
        Integer numValueOf6;
        List list6;
        ?? r48;
        List arrayList4;
        q.e eVar8;
        int i11;
        ?? r14;
        Object obj3;
        ?? r15;
        ?? r19;
        ?? r110;
        List arrayList5;
        j1 j1Var6 = (j1) this.f20791a;
        w8.z.e(str);
        w8.z.h(list);
        w8.z.h(list2);
        this.f35398d = str;
        this.f35399e = new HashSet();
        this.f35400f = new q.e();
        this.C = l10;
        this.D = l11;
        Iterator it9 = list.iterator();
        while (true) {
            if (!it9.hasNext()) {
                z8 = false;
                break;
            }
            if ("_s".equals(((o9) it9.next()).y())) {
                z8 = true;
                break;
            }
        }
        com.google.android.gms.internal.measurement.y3.a();
        boolean zK = j1Var6.f35597d.K(this.f35398d, e0.F0);
        com.google.android.gms.internal.measurement.y3.a();
        boolean zK2 = j1Var6.f35597d.K(this.f35398d, e0.E0);
        z3 z3Var = this.f35702b;
        if (z8) {
            m mVarG2 = z3Var.g0();
            String str13 = this.f35398d;
            mVarG2.y();
            mVarG2.x();
            w8.z.e(str13);
            ContentValues contentValues2 = new ContentValues();
            contentValues2.put("current_session_count", (Integer) 0);
            try {
                mVarG2.q0().update("events", contentValues2, "app_id = ?", new String[]{str13});
            } catch (SQLiteException e10) {
                ((j1) mVarG2.f20791a).c().B().g("Error resetting session-scoped event counts. appId", t0.G(str13), e10);
            }
        }
        Map map10 = Collections.EMPTY_MAP;
        String str14 = "Failed to merge filter. appId";
        Object objG = "Database error querying filters. appId";
        String str15 = "audience_id";
        try {
            try {
                try {
                    if (zK2 && zK) {
                        m mVarG3 = z3Var.g0();
                        j1 j1Var7 = (j1) mVarG3.f20791a;
                        String str16 = this.f35398d;
                        w8.z.e(str16);
                        z10 = z8;
                        q.e eVar9 = new q.e();
                        try {
                            ?? Query2 = mVarG3.q0().query("event_filters", new String[]{"audience_id", "data"}, "app_id=?", new String[]{str16}, null, null, null);
                            try {
                                try {
                                    if (Query2.moveToFirst()) {
                                        str2 = "data";
                                        Query2 = Query2;
                                        ?? r111 = "event_filters";
                                        while (true) {
                                            try {
                                                try {
                                                    c8 c8Var = (c8) ((b8) b4.k0(c8.F(), Query2.getBlob(1))).f();
                                                    if (c8Var.z()) {
                                                        Integer numValueOf7 = Integer.valueOf(Query2.getInt(0));
                                                        List list7 = (List) eVar9.get(numValueOf7);
                                                        if (list7 == null) {
                                                            arrayList5 = new ArrayList();
                                                            eVar9.put(numValueOf7, arrayList5);
                                                        } else {
                                                            arrayList5 = list7;
                                                        }
                                                        arrayList5.add(c8Var);
                                                        r111 = Query2;
                                                    } else {
                                                        r111 = Query2;
                                                    }
                                                } catch (IOException e11) {
                                                    r111 = Query2;
                                                    j1Var7.c().B().g("Failed to merge filter. appId", t0.G(str16), e11);
                                                }
                                                try {
                                                    if (!r111.moveToNext()) {
                                                        break;
                                                    }
                                                    Query2 = r111;
                                                    r111 = r111;
                                                } catch (SQLiteException e12) {
                                                    e = e12;
                                                    r110 = r111;
                                                    r15 = r110;
                                                    try {
                                                        j1Var7.c().B().g("Database error querying filters. appId", t0.G(str16), e);
                                                        map10 = Collections.EMPTY_MAP;
                                                        if (r15 != 0) {
                                                            r15.close();
                                                        }
                                                        map = map10;
                                                    } catch (Throwable th2) {
                                                        th = th2;
                                                        if (r15 != 0) {
                                                            r15.close();
                                                        }
                                                        throw th;
                                                    }
                                                } catch (Throwable th3) {
                                                    th = th3;
                                                    r19 = r111;
                                                    r15 = r19;
                                                    if (r15 != 0) {
                                                        r15.close();
                                                    }
                                                    throw th;
                                                }
                                            } catch (SQLiteException e13) {
                                                e = e13;
                                                r110 = Query2;
                                                r15 = r110;
                                                j1Var7.c().B().g("Database error querying filters. appId", t0.G(str16), e);
                                                map10 = Collections.EMPTY_MAP;
                                                if (r15 != 0) {
                                                    r15.close();
                                                }
                                                map = map10;
                                                m mVarG4 = z3Var.g0();
                                                obj = (j1) mVarG4.f20791a;
                                                r7 = this.f35398d;
                                                mVarG4.y();
                                                mVarG4.x();
                                                w8.z.e(r7);
                                                cursorQuery = mVarG4.q0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r7}, null, null, null);
                                                if (cursorQuery.moveToFirst()) {
                                                    eVar8 = new q.e();
                                                    r17 = obj;
                                                    r21 = r7;
                                                    while (true) {
                                                        try {
                                                            i11 = cursorQuery.getInt(0);
                                                            try {
                                                                z9 z9Var4 = (z9) ((y9) b4.k0(z9.B(), cursorQuery.getBlob(1))).f();
                                                                Object objValueOf = Integer.valueOf(i11);
                                                                eVar8.put(objValueOf, z9Var4);
                                                                str3 = str14;
                                                                obj2 = objG;
                                                                obj3 = objValueOf;
                                                                r14 = r21;
                                                            } catch (IOException e14) {
                                                                xs xsVarB = r17.c().B();
                                                                str3 = str14;
                                                                str14 = "Failed to merge filter results. appId, audienceId, error";
                                                                obj2 = objG;
                                                                try {
                                                                    objG = t0.G(r21);
                                                                    Integer numValueOf8 = Integer.valueOf(i11);
                                                                    xsVarB.h("Failed to merge filter results. appId, audienceId, error", objG, numValueOf8, e14);
                                                                    obj3 = xsVarB;
                                                                    r14 = numValueOf8;
                                                                } catch (SQLiteException e15) {
                                                                    e = e15;
                                                                    r21 = r21;
                                                                    r17.c().B().g("Database error querying filter results. appId", t0.G(r21), e);
                                                                    Map map11 = Collections.EMPTY_MAP;
                                                                    if (cursorQuery != null) {
                                                                        cursorQuery.close();
                                                                    }
                                                                    map2 = map11;
                                                                    if (map2.isEmpty()) {
                                                                        str5 = "audience_id";
                                                                        j1Var = j1Var6;
                                                                    } else {
                                                                        HashSet<Integer> hashSet = new HashSet(map2.keySet());
                                                                        if (z10) {
                                                                            String str17 = this.f35398d;
                                                                            mVarG0 = z3Var.g0();
                                                                            str6 = this.f35398d;
                                                                            mVarG0.y();
                                                                            mVarG0.x();
                                                                            w8.z.e(str6);
                                                                            eVar3 = new q.e();
                                                                            try {
                                                                                try {
                                                                                    cursorRawQuery = mVarG0.q0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                                                    try {
                                                                                        if (cursorRawQuery.moveToFirst()) {
                                                                                            do {
                                                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                                                arrayList = (List) eVar3.get(numValueOf2);
                                                                                                if (arrayList == null) {
                                                                                                    arrayList = new ArrayList();
                                                                                                    eVar3.put(numValueOf2, arrayList);
                                                                                                }
                                                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                                            } while (cursorRawQuery.moveToNext());
                                                                                        } else {
                                                                                            eVar3 = Collections.EMPTY_MAP;
                                                                                        }
                                                                                    } catch (SQLiteException e16) {
                                                                                        e = e16;
                                                                                        ((j1) mVarG0.f20791a).c().B().g("Database error querying scoped filters. appId", t0.G(str6), e);
                                                                                        eVar3 = Collections.EMPTY_MAP;
                                                                                        r11 = eVar3;
                                                                                        if (cursorRawQuery != null) {
                                                                                        }
                                                                                        w8.z.e(str17);
                                                                                        eVar4 = new q.e();
                                                                                        if (!map2.isEmpty()) {
                                                                                            it2 = map2.keySet().iterator();
                                                                                            while (it2.hasNext()) {
                                                                                                num = (Integer) it2.next();
                                                                                                num.getClass();
                                                                                                z9Var3 = (z9) map2.get(num);
                                                                                                list4 = (List) r11.get(num);
                                                                                                if (list4 != null) {
                                                                                                }
                                                                                                r18 = r11;
                                                                                                it3 = it2;
                                                                                                j1Var2 = j1Var6;
                                                                                                eVar4.put(num, z9Var3);
                                                                                                r11 = r18;
                                                                                                str15 = str15;
                                                                                                it2 = it3;
                                                                                                j1Var6 = j1Var2;
                                                                                            }
                                                                                        }
                                                                                        str4 = str15;
                                                                                        j1Var = j1Var6;
                                                                                        map3 = eVar4;
                                                                                        map5 = map3;
                                                                                        map4 = map2;
                                                                                        for (Integer num4 : hashSet) {
                                                                                            num4.getClass();
                                                                                            z9Var = (z9) map5.get(num4);
                                                                                            bitSet = new BitSet();
                                                                                            bitSet2 = new BitSet();
                                                                                            eVar = new q.e();
                                                                                            if (z9Var != null) {
                                                                                                for (m9 m9Var : z9Var.x()) {
                                                                                                    if (m9Var.t()) {
                                                                                                        z9 z9Var5 = z9Var;
                                                                                                        Integer numValueOf9 = Integer.valueOf(m9Var.u());
                                                                                                        if (m9Var.v()) {
                                                                                                            lValueOf = Long.valueOf(m9Var.w());
                                                                                                        } else {
                                                                                                            lValueOf = null;
                                                                                                        }
                                                                                                        eVar.put(numValueOf9, lValueOf);
                                                                                                        z9Var = z9Var5;
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            z9Var2 = z9Var;
                                                                                            eVar2 = new q.e();
                                                                                            if (z9Var2 != null) {
                                                                                                it = z9Var2.z().iterator();
                                                                                                while (it.hasNext()) {
                                                                                                    baVar = (ba) it.next();
                                                                                                    if (!baVar.t()) {
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                            Map map12 = map5;
                                                                                            if (z9Var2 != null) {
                                                                                                i4 = 0;
                                                                                                while (i4 < z9Var2.u() * 64) {
                                                                                                    if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.t(), i4)) {
                                                                                                        z11 = zK;
                                                                                                        j1Var.c().F().g("Filter already evaluated. audience ID, filter ID", num4, Integer.valueOf(i4));
                                                                                                        bitSet2.set(i4);
                                                                                                        if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.v(), i4)) {
                                                                                                            bitSet.set(i4);
                                                                                                        }
                                                                                                        i4++;
                                                                                                        zK = z11;
                                                                                                    } else {
                                                                                                        z11 = zK;
                                                                                                    }
                                                                                                    eVar.remove(Integer.valueOf(i4));
                                                                                                    i4++;
                                                                                                    zK = z11;
                                                                                                }
                                                                                            }
                                                                                            boolean z13 = zK;
                                                                                            z9 z9Var6 = (z9) map4.get(num4);
                                                                                            if (zK2) {
                                                                                                for (c8 c8Var2 : list3) {
                                                                                                    int iU2 = c8Var2.u();
                                                                                                    Integer num5 = num4;
                                                                                                    jLongValue = this.D.longValue() / 1000;
                                                                                                    if (c8Var2.C()) {
                                                                                                        jLongValue = this.C.longValue() / 1000;
                                                                                                    }
                                                                                                    numValueOf = Integer.valueOf(iU2);
                                                                                                    if (eVar.containsKey(numValueOf)) {
                                                                                                        eVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                                                    }
                                                                                                    if (eVar2.containsKey(numValueOf)) {
                                                                                                        eVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                                    }
                                                                                                    num4 = num5;
                                                                                                }
                                                                                            }
                                                                                            this.f35400f.put(num4, new h4(this, this.f35398d, z9Var6, bitSet, bitSet2, eVar, eVar2));
                                                                                            map = map;
                                                                                            zK = z13;
                                                                                            map4 = map4;
                                                                                            zK2 = zK2;
                                                                                            str3 = str3;
                                                                                            map5 = map12;
                                                                                        }
                                                                                        str5 = str4;
                                                                                        str7 = str2;
                                                                                        String str18 = str3;
                                                                                        ?? r16 = obj2;
                                                                                        if (!list.isEmpty()) {
                                                                                            gVar = new rc.g(this);
                                                                                            eVar6 = new q.e();
                                                                                            for (o9 o9Var : list) {
                                                                                                o9VarA = gVar.a(o9Var, this.f35398d);
                                                                                                if (o9VarA != null) {
                                                                                                    rVarJ0 = z3Var.g0().j0(this.f35398d, o9Var, o9VarA.y());
                                                                                                    z3Var.g0().a0("events", rVarJ0);
                                                                                                    if (z2) {
                                                                                                        continue;
                                                                                                    } else {
                                                                                                        j = rVarJ0.f35705c;
                                                                                                        strY = o9VarA.y();
                                                                                                        map8 = (Map) eVar6.get(strY);
                                                                                                        if (map8 == null) {
                                                                                                            m mVarG5 = z3Var.g0();
                                                                                                            j1 j1Var8 = (j1) mVarG5.f20791a;
                                                                                                            str11 = this.f35398d;
                                                                                                            mVarG5.y();
                                                                                                            mVarG5.x();
                                                                                                            w8.z.e(str11);
                                                                                                            w8.z.e(strY);
                                                                                                            eVar7 = new q.e();
                                                                                                            try {
                                                                                                                Query = mVarG5.q0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strY}, null, null, null);
                                                                                                                try {
                                                                                                                    try {
                                                                                                                        if (Query.moveToFirst()) {
                                                                                                                            str12 = str11;
                                                                                                                            Query = Query;
                                                                                                                            r46 = list;
                                                                                                                            while (true) {
                                                                                                                                try {
                                                                                                                                    try {
                                                                                                                                        c8 c8Var3 = (c8) ((b8) b4.k0(c8.F(), Query.getBlob(1))).f();
                                                                                                                                        numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                                                                                        list6 = (List) eVar7.get(numValueOf6);
                                                                                                                                        if (list6 == null) {
                                                                                                                                            r46 = Query;
                                                                                                                                            try {
                                                                                                                                                arrayList4 = new ArrayList();
                                                                                                                                                eVar7.put(numValueOf6, arrayList4);
                                                                                                                                                r48 = r46;
                                                                                                                                            } catch (SQLiteException e17) {
                                                                                                                                                e = e17;
                                                                                                                                                r45 = r46;
                                                                                                                                                r13 = r45;
                                                                                                                                                r42 = r45;
                                                                                                                                                try {
                                                                                                                                                    j1Var8.c().B().g(r16, t0.G(str12), e);
                                                                                                                                                    map8 = Collections.EMPTY_MAP;
                                                                                                                                                    r43 = r42;
                                                                                                                                                    if (r13 != 0) {
                                                                                                                                                        r13.close();
                                                                                                                                                        r43 = r42;
                                                                                                                                                    }
                                                                                                                                                } catch (Throwable th4) {
                                                                                                                                                    th = th4;
                                                                                                                                                    r12 = r13;
                                                                                                                                                    if (r12 != 0) {
                                                                                                                                                        r12.close();
                                                                                                                                                    }
                                                                                                                                                    throw th;
                                                                                                                                                }
                                                                                                                                            } catch (Throwable th5) {
                                                                                                                                                th = th5;
                                                                                                                                                r44 = r46;
                                                                                                                                                r12 = r44;
                                                                                                                                                if (r12 != 0) {
                                                                                                                                                    r12.close();
                                                                                                                                                }
                                                                                                                                                throw th;
                                                                                                                                            }
                                                                                                                                        } else {
                                                                                                                                            r48 = Query;
                                                                                                                                            arrayList4 = list6;
                                                                                                                                        }
                                                                                                                                        arrayList4.add(c8Var3);
                                                                                                                                        r47 = r48;
                                                                                                                                    } catch (IOException e18) {
                                                                                                                                        r47 = Query;
                                                                                                                                        j1Var8.c().B().g(str18, t0.G(str12), e18);
                                                                                                                                    }
                                                                                                                                    if (!r47.moveToNext()) {
                                                                                                                                        break;
                                                                                                                                    }
                                                                                                                                    Query = r47;
                                                                                                                                    r46 = r47;
                                                                                                                                } catch (SQLiteException e19) {
                                                                                                                                    e = e19;
                                                                                                                                    r45 = Query;
                                                                                                                                    r13 = r45;
                                                                                                                                    r42 = r45;
                                                                                                                                    j1Var8.c().B().g(r16, t0.G(str12), e);
                                                                                                                                    map8 = Collections.EMPTY_MAP;
                                                                                                                                    r43 = r42;
                                                                                                                                    if (r13 != 0) {
                                                                                                                                        r13.close();
                                                                                                                                        r43 = r42;
                                                                                                                                    }
                                                                                                                                    eVar6.put(strY, map8);
                                                                                                                                    list = r43;
                                                                                                                                    for (Integer num6 : map8.keySet()) {
                                                                                                                                        iIntValue2 = num6.intValue();
                                                                                                                                        if (this.f35399e.contains(num6)) {
                                                                                                                                            j1Var.c().F().f(num6, "Skipping failed audience ID");
                                                                                                                                        } else {
                                                                                                                                            it8 = ((List) map8.get(num6)).iterator();
                                                                                                                                            zA = true;
                                                                                                                                            while (true) {
                                                                                                                                                if (!it8.hasNext()) {
                                                                                                                                                    map9 = map8;
                                                                                                                                                    gVar2 = gVar;
                                                                                                                                                    num3 = num6;
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                c8 c8Var4 = (c8) it8.next();
                                                                                                                                                gVar2 = gVar;
                                                                                                                                                num3 = num6;
                                                                                                                                                map9 = map8;
                                                                                                                                                bVar2 = new b(this, this.f35398d, iIntValue2, c8Var4, 0);
                                                                                                                                                Long l12 = this.C;
                                                                                                                                                Long l13 = this.D;
                                                                                                                                                iU = c8Var4.u();
                                                                                                                                                h4Var = (h4) this.f35400f.get(num3);
                                                                                                                                                if (h4Var == null) {
                                                                                                                                                    z12 = false;
                                                                                                                                                } else {
                                                                                                                                                    z12 = h4Var.f35572d.get(iU);
                                                                                                                                                }
                                                                                                                                                zA = bVar2.a(l12, l13, o9VarA, j, rVarJ0, z12);
                                                                                                                                                if (!zA) {
                                                                                                                                                    this.f35399e.add(num3);
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                D(num3).a(bVar2);
                                                                                                                                                num6 = num3;
                                                                                                                                                map8 = map9;
                                                                                                                                                gVar = gVar2;
                                                                                                                                            }
                                                                                                                                            if (!zA) {
                                                                                                                                                this.f35399e.add(num3);
                                                                                                                                            }
                                                                                                                                            gVar = gVar2;
                                                                                                                                            map8 = map9;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                }
                                                                                                                            }
                                                                                                                            r47.close();
                                                                                                                            map8 = eVar7;
                                                                                                                            r43 = r47;
                                                                                                                        } else {
                                                                                                                            ?? r49 = Query;
                                                                                                                            map8 = Collections.EMPTY_MAP;
                                                                                                                            r49.close();
                                                                                                                            r43 = r49;
                                                                                                                        }
                                                                                                                    } catch (SQLiteException e20) {
                                                                                                                        e = e20;
                                                                                                                        str12 = str11;
                                                                                                                    }
                                                                                                                } catch (Throwable th6) {
                                                                                                                    th = th6;
                                                                                                                    r44 = Query;
                                                                                                                }
                                                                                                            } catch (SQLiteException e21) {
                                                                                                                e = e21;
                                                                                                                str12 = str11;
                                                                                                                r13 = 0;
                                                                                                                r42 = list;
                                                                                                            } catch (Throwable th7) {
                                                                                                                th = th7;
                                                                                                                r12 = 0;
                                                                                                            }
                                                                                                            eVar6.put(strY, map8);
                                                                                                            list = r43;
                                                                                                        } else {
                                                                                                            list = list;
                                                                                                        }
                                                                                                        while (r19.hasNext()) {
                                                                                                            iIntValue2 = num6.intValue();
                                                                                                            if (this.f35399e.contains(num6)) {
                                                                                                                j1Var.c().F().f(num6, "Skipping failed audience ID");
                                                                                                            } else {
                                                                                                                it8 = ((List) map8.get(num6)).iterator();
                                                                                                                zA = true;
                                                                                                                while (true) {
                                                                                                                    if (!it8.hasNext()) {
                                                                                                                        map9 = map8;
                                                                                                                        gVar2 = gVar;
                                                                                                                        num3 = num6;
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    c8 c8Var5 = (c8) it8.next();
                                                                                                                    gVar2 = gVar;
                                                                                                                    num3 = num6;
                                                                                                                    map9 = map8;
                                                                                                                    bVar2 = new b(this, this.f35398d, iIntValue2, c8Var5, 0);
                                                                                                                    Long l14 = this.C;
                                                                                                                    Long l15 = this.D;
                                                                                                                    iU = c8Var5.u();
                                                                                                                    h4Var = (h4) this.f35400f.get(num3);
                                                                                                                    if (h4Var == null) {
                                                                                                                        z12 = false;
                                                                                                                    } else {
                                                                                                                        z12 = h4Var.f35572d.get(iU);
                                                                                                                    }
                                                                                                                    zA = bVar2.a(l14, l15, o9VarA, j, rVarJ0, z12);
                                                                                                                    if (!zA) {
                                                                                                                        this.f35399e.add(num3);
                                                                                                                        break;
                                                                                                                    }
                                                                                                                    D(num3).a(bVar2);
                                                                                                                    num6 = num3;
                                                                                                                    map8 = map9;
                                                                                                                    gVar = gVar2;
                                                                                                                }
                                                                                                                if (!zA) {
                                                                                                                    this.f35399e.add(num3);
                                                                                                                }
                                                                                                                gVar = gVar2;
                                                                                                                map8 = map9;
                                                                                                            }
                                                                                                        }
                                                                                                    }
                                                                                                }
                                                                                            }
                                                                                        }
                                                                                        if (!z2) {
                                                                                            return new ArrayList();
                                                                                        }
                                                                                        if (!list2.isEmpty()) {
                                                                                            q.e eVar10 = new q.e();
                                                                                            it4 = list2.iterator();
                                                                                            uVar = eVar10;
                                                                                            while (it4.hasNext()) {
                                                                                                fa faVar = (fa) it4.next();
                                                                                                strV = faVar.v();
                                                                                                map6 = (Map) uVar.get(strV);
                                                                                                if (map6 == null) {
                                                                                                    m mVarG6 = z3Var.g0();
                                                                                                    j1Var4 = (j1) mVarG6.f20791a;
                                                                                                    str9 = this.f35398d;
                                                                                                    mVarG6.y();
                                                                                                    mVarG6.x();
                                                                                                    w8.z.e(str9);
                                                                                                    w8.z.e(strV);
                                                                                                    eVar5 = new q.e();
                                                                                                    try {
                                                                                                        cursorQuery2 = mVarG6.q0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strV}, null, null, null);
                                                                                                        try {
                                                                                                            try {
                                                                                                                if (cursorQuery2.moveToFirst()) {
                                                                                                                    it5 = it4;
                                                                                                                    while (true) {
                                                                                                                        try {
                                                                                                                            try {
                                                                                                                                i8 i8Var2 = (i8) ((h8) b4.k0(i8.B(), cursorQuery2.getBlob(1))).f();
                                                                                                                                numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                                                                list5 = (List) eVar5.get(numValueOf5);
                                                                                                                                if (list5 == null) {
                                                                                                                                    j1Var5 = j1Var4;
                                                                                                                                    try {
                                                                                                                                        arrayList3 = new ArrayList();
                                                                                                                                        eVar5.put(numValueOf5, arrayList3);
                                                                                                                                    } catch (SQLiteException e22) {
                                                                                                                                        e = e22;
                                                                                                                                        str10 = str9;
                                                                                                                                        cursor = cursorQuery2;
                                                                                                                                        try {
                                                                                                                                            j1Var5.c().B().g(r16, t0.G(str10), e);
                                                                                                                                            map6 = Collections.EMPTY_MAP;
                                                                                                                                            if (cursor != null) {
                                                                                                                                                cursor.close();
                                                                                                                                            }
                                                                                                                                            uVar.put(strV, map6);
                                                                                                                                            it6 = map6.keySet().iterator();
                                                                                                                                            uVar2 = uVar;
                                                                                                                                            while (it6.hasNext()) {
                                                                                                                                                num2 = (Integer) it6.next();
                                                                                                                                                iIntValue = num2.intValue();
                                                                                                                                                if (this.f35399e.contains(num2)) {
                                                                                                                                                    j1Var.c().F().f(num2, "Skipping failed audience ID");
                                                                                                                                                    break;
                                                                                                                                                }
                                                                                                                                                it7 = ((List) map6.get(num2)).iterator();
                                                                                                                                                zB = true;
                                                                                                                                                uVar3 = uVar2;
                                                                                                                                                while (true) {
                                                                                                                                                    if (it7.hasNext()) {
                                                                                                                                                        i8Var = (i8) it7.next();
                                                                                                                                                        map7 = map6;
                                                                                                                                                        if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                                                                                                                            xs xsVarF = j1Var.c().F();
                                                                                                                                                            if (i8Var.t()) {
                                                                                                                                                                numValueOf4 = Integer.valueOf(i8Var.u());
                                                                                                                                                            } else {
                                                                                                                                                                numValueOf4 = null;
                                                                                                                                                            }
                                                                                                                                                            xsVarF.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                                                                                                                            j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                                                                                                                                        }
                                                                                                                                                        if (i8Var.t()) {
                                                                                                                                                        }
                                                                                                                                                        xs xsVarD = j1Var.c().D();
                                                                                                                                                        s0 s0VarG = t0.G(this.f35398d);
                                                                                                                                                        if (i8Var.t()) {
                                                                                                                                                            numValueOf3 = Integer.valueOf(i8Var.u());
                                                                                                                                                        } else {
                                                                                                                                                            numValueOf3 = null;
                                                                                                                                                        }
                                                                                                                                                        xsVarD.g("Invalid property filter ID. appId, id", s0VarG, String.valueOf(numValueOf3));
                                                                                                                                                        this.f35399e.add(num2);
                                                                                                                                                        map6 = map7;
                                                                                                                                                        uVar2 = uVar3;
                                                                                                                                                        it6 = it6;
                                                                                                                                                    } else {
                                                                                                                                                        map7 = map6;
                                                                                                                                                        uVar3 = uVar3;
                                                                                                                                                        it6 = it6;
                                                                                                                                                    }
                                                                                                                                                    if (!zB) {
                                                                                                                                                        this.f35399e.add(num2);
                                                                                                                                                    }
                                                                                                                                                    map6 = map7;
                                                                                                                                                    uVar2 = uVar3;
                                                                                                                                                    it6 = it6;
                                                                                                                                                    D(num2).a(bVar);
                                                                                                                                                    iIntValue = i10;
                                                                                                                                                    map6 = map7;
                                                                                                                                                    uVar3 = uVar3;
                                                                                                                                                    it6 = it6;
                                                                                                                                                }
                                                                                                                                            }
                                                                                                                                            it4 = it5;
                                                                                                                                            uVar = uVar2;
                                                                                                                                        } catch (Throwable th8) {
                                                                                                                                            th = th8;
                                                                                                                                            if (cursor != null) {
                                                                                                                                                cursor.close();
                                                                                                                                            }
                                                                                                                                            throw th;
                                                                                                                                        }
                                                                                                                                    }
                                                                                                                                } else {
                                                                                                                                    j1Var5 = j1Var4;
                                                                                                                                    arrayList3 = list5;
                                                                                                                                }
                                                                                                                                arrayList3.add(i8Var2);
                                                                                                                                str10 = str9;
                                                                                                                            } catch (IOException e23) {
                                                                                                                                j1Var5 = j1Var4;
                                                                                                                                str10 = str9;
                                                                                                                                j1Var5.c().B().g("Failed to merge filter", t0.G(str10), e23);
                                                                                                                            }
                                                                                                                            try {
                                                                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                j1Var4 = j1Var5;
                                                                                                                                str9 = str10;
                                                                                                                            } catch (SQLiteException e24) {
                                                                                                                                e = e24;
                                                                                                                                cursor = cursorQuery2;
                                                                                                                                j1Var5.c().B().g(r16, t0.G(str10), e);
                                                                                                                                map6 = Collections.EMPTY_MAP;
                                                                                                                                if (cursor != null) {
                                                                                                                                    cursor.close();
                                                                                                                                }
                                                                                                                            }
                                                                                                                        } catch (SQLiteException e25) {
                                                                                                                            e = e25;
                                                                                                                            j1Var5 = j1Var4;
                                                                                                                            str10 = str9;
                                                                                                                            cursor = cursorQuery2;
                                                                                                                            j1Var5.c().B().g(r16, t0.G(str10), e);
                                                                                                                            map6 = Collections.EMPTY_MAP;
                                                                                                                            if (cursor != null) {
                                                                                                                                cursor.close();
                                                                                                                            }
                                                                                                                            uVar.put(strV, map6);
                                                                                                                            it6 = map6.keySet().iterator();
                                                                                                                            uVar2 = uVar;
                                                                                                                            while (it6.hasNext()) {
                                                                                                                                num2 = (Integer) it6.next();
                                                                                                                                iIntValue = num2.intValue();
                                                                                                                                if (this.f35399e.contains(num2)) {
                                                                                                                                    j1Var.c().F().f(num2, "Skipping failed audience ID");
                                                                                                                                    break;
                                                                                                                                    break;
                                                                                                                                }
                                                                                                                                it7 = ((List) map6.get(num2)).iterator();
                                                                                                                                zB = true;
                                                                                                                                uVar3 = uVar2;
                                                                                                                                while (true) {
                                                                                                                                    if (it7.hasNext()) {
                                                                                                                                        i8Var = (i8) it7.next();
                                                                                                                                        map7 = map6;
                                                                                                                                        if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                                                                                                            xs xsVarF2 = j1Var.c().F();
                                                                                                                                            if (i8Var.t()) {
                                                                                                                                                numValueOf4 = Integer.valueOf(i8Var.u());
                                                                                                                                            } else {
                                                                                                                                                numValueOf4 = null;
                                                                                                                                            }
                                                                                                                                            xsVarF2.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                                                                                                            j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                                                                                                                        }
                                                                                                                                        if (i8Var.t()) {
                                                                                                                                        }
                                                                                                                                        xs xsVarD2 = j1Var.c().D();
                                                                                                                                        s0 s0VarG2 = t0.G(this.f35398d);
                                                                                                                                        if (i8Var.t()) {
                                                                                                                                            numValueOf3 = Integer.valueOf(i8Var.u());
                                                                                                                                        } else {
                                                                                                                                            numValueOf3 = null;
                                                                                                                                        }
                                                                                                                                        xsVarD2.g("Invalid property filter ID. appId, id", s0VarG2, String.valueOf(numValueOf3));
                                                                                                                                        this.f35399e.add(num2);
                                                                                                                                        map6 = map7;
                                                                                                                                        uVar2 = uVar3;
                                                                                                                                        it6 = it6;
                                                                                                                                    } else {
                                                                                                                                        map7 = map6;
                                                                                                                                        uVar3 = uVar3;
                                                                                                                                        it6 = it6;
                                                                                                                                    }
                                                                                                                                    if (!zB) {
                                                                                                                                        this.f35399e.add(num2);
                                                                                                                                    }
                                                                                                                                    map6 = map7;
                                                                                                                                    uVar2 = uVar3;
                                                                                                                                    it6 = it6;
                                                                                                                                    D(num2).a(bVar);
                                                                                                                                    iIntValue = i10;
                                                                                                                                    map6 = map7;
                                                                                                                                    uVar3 = uVar3;
                                                                                                                                    it6 = it6;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            it4 = it5;
                                                                                                                            uVar = uVar2;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    cursorQuery2.close();
                                                                                                                    map6 = eVar5;
                                                                                                                } else {
                                                                                                                    it5 = it4;
                                                                                                                    map6 = Collections.EMPTY_MAP;
                                                                                                                    cursorQuery2.close();
                                                                                                                }
                                                                                                            } catch (Throwable th9) {
                                                                                                                th = th9;
                                                                                                                cursor = cursorQuery2;
                                                                                                                if (cursor != null) {
                                                                                                                    cursor.close();
                                                                                                                }
                                                                                                                throw th;
                                                                                                            }
                                                                                                        } catch (SQLiteException e26) {
                                                                                                            e = e26;
                                                                                                            it5 = it4;
                                                                                                        }
                                                                                                    } catch (SQLiteException e27) {
                                                                                                        e = e27;
                                                                                                        it5 = it4;
                                                                                                        j1Var5 = j1Var4;
                                                                                                        str10 = str9;
                                                                                                        cursor = null;
                                                                                                    } catch (Throwable th10) {
                                                                                                        th = th10;
                                                                                                        cursor = null;
                                                                                                    }
                                                                                                    uVar.put(strV, map6);
                                                                                                } else {
                                                                                                    it5 = it4;
                                                                                                }
                                                                                                it6 = map6.keySet().iterator();
                                                                                                uVar2 = uVar;
                                                                                                while (it6.hasNext()) {
                                                                                                    num2 = (Integer) it6.next();
                                                                                                    iIntValue = num2.intValue();
                                                                                                    if (this.f35399e.contains(num2)) {
                                                                                                        j1Var.c().F().f(num2, "Skipping failed audience ID");
                                                                                                        break;
                                                                                                        break;
                                                                                                    }
                                                                                                    it7 = ((List) map6.get(num2)).iterator();
                                                                                                    zB = true;
                                                                                                    uVar3 = uVar2;
                                                                                                    while (true) {
                                                                                                        if (it7.hasNext()) {
                                                                                                            i8Var = (i8) it7.next();
                                                                                                            map7 = map6;
                                                                                                            if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                                                                                xs xsVarF3 = j1Var.c().F();
                                                                                                                if (i8Var.t()) {
                                                                                                                    numValueOf4 = Integer.valueOf(i8Var.u());
                                                                                                                } else {
                                                                                                                    numValueOf4 = null;
                                                                                                                }
                                                                                                                xsVarF3.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                                                                                j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                                                                                            }
                                                                                                            if (i8Var.t()) {
                                                                                                            }
                                                                                                            xs xsVarD3 = j1Var.c().D();
                                                                                                            s0 s0VarG3 = t0.G(this.f35398d);
                                                                                                            if (i8Var.t()) {
                                                                                                                numValueOf3 = Integer.valueOf(i8Var.u());
                                                                                                            } else {
                                                                                                                numValueOf3 = null;
                                                                                                            }
                                                                                                            xsVarD3.g("Invalid property filter ID. appId, id", s0VarG3, String.valueOf(numValueOf3));
                                                                                                            this.f35399e.add(num2);
                                                                                                            map6 = map7;
                                                                                                            uVar2 = uVar3;
                                                                                                            it6 = it6;
                                                                                                        } else {
                                                                                                            map7 = map6;
                                                                                                            uVar3 = uVar3;
                                                                                                            it6 = it6;
                                                                                                        }
                                                                                                        if (!zB) {
                                                                                                            this.f35399e.add(num2);
                                                                                                        }
                                                                                                        map6 = map7;
                                                                                                        uVar2 = uVar3;
                                                                                                        it6 = it6;
                                                                                                        D(num2).a(bVar);
                                                                                                        iIntValue = i10;
                                                                                                        map6 = map7;
                                                                                                        uVar3 = uVar3;
                                                                                                        it6 = it6;
                                                                                                    }
                                                                                                }
                                                                                                it4 = it5;
                                                                                                uVar = uVar2;
                                                                                            }
                                                                                        }
                                                                                        arrayList2 = new ArrayList();
                                                                                        q.b<Integer> bVar3 = (q.b) this.f35400f.keySet();
                                                                                        bVar3.removeAll(this.f35399e);
                                                                                        for (Integer num7 : bVar3) {
                                                                                            int iIntValue3 = num7.intValue();
                                                                                            h4 h4Var2 = (h4) this.f35400f.get(num7);
                                                                                            w8.z.h(h4Var2);
                                                                                            g9 g9VarB = h4Var2.b(iIntValue3);
                                                                                            arrayList2.add(g9VarB);
                                                                                            mVarG1 = z3Var.g0();
                                                                                            j1Var3 = (j1) mVarG1.f20791a;
                                                                                            str8 = this.f35398d;
                                                                                            z9 z9VarV = g9VarB.v();
                                                                                            mVarG1.y();
                                                                                            mVarG1.x();
                                                                                            w8.z.e(str8);
                                                                                            w8.z.h(z9VarV);
                                                                                            byte[] bArrA = z9VarV.a();
                                                                                            contentValues = new ContentValues();
                                                                                            contentValues.put("app_id", str8);
                                                                                            contentValues.put(str5, num7);
                                                                                            contentValues.put("current_results", bArrA);
                                                                                            try {
                                                                                                try {
                                                                                                    if (mVarG1.q0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                                                        j1Var3.c().B().f(t0.G(str8), "Failed to insert filter results (got -1). appId");
                                                                                                    }
                                                                                                } catch (SQLiteException e28) {
                                                                                                    e = e28;
                                                                                                    j1Var3.c().B().g("Error storing filter results. appId", t0.G(str8), e);
                                                                                                }
                                                                                            } catch (SQLiteException e29) {
                                                                                                e = e29;
                                                                                            }
                                                                                        }
                                                                                        return arrayList2;
                                                                                    }
                                                                                } catch (SQLiteException e30) {
                                                                                    e = e30;
                                                                                    cursorRawQuery = null;
                                                                                } catch (Throwable th11) {
                                                                                    th = th11;
                                                                                    r10 = 0;
                                                                                    if (r10 != 0) {
                                                                                        r10.close();
                                                                                    }
                                                                                    throw th;
                                                                                }
                                                                                cursorRawQuery.close();
                                                                                r11 = eVar3;
                                                                                w8.z.e(str17);
                                                                                eVar4 = new q.e();
                                                                                if (!map2.isEmpty()) {
                                                                                    it2 = map2.keySet().iterator();
                                                                                    while (it2.hasNext()) {
                                                                                        num = (Integer) it2.next();
                                                                                        num.getClass();
                                                                                        z9Var3 = (z9) map2.get(num);
                                                                                        list4 = (List) r11.get(num);
                                                                                        if (list4 != null) {
                                                                                        }
                                                                                        r18 = r11;
                                                                                        it3 = it2;
                                                                                        j1Var2 = j1Var6;
                                                                                        eVar4.put(num, z9Var3);
                                                                                        r11 = r18;
                                                                                        str15 = str15;
                                                                                        it2 = it3;
                                                                                        j1Var6 = j1Var2;
                                                                                    }
                                                                                }
                                                                                str4 = str15;
                                                                                j1Var = j1Var6;
                                                                                map3 = eVar4;
                                                                            } catch (Throwable th12) {
                                                                                th = th12;
                                                                                r10 = hashSet;
                                                                            }
                                                                        } else {
                                                                            str4 = "audience_id";
                                                                            j1Var = j1Var6;
                                                                            map3 = map2;
                                                                        }
                                                                        map5 = map3;
                                                                        map4 = map2;
                                                                        while (r17.hasNext()) {
                                                                            num4.getClass();
                                                                            z9Var = (z9) map5.get(num4);
                                                                            bitSet = new BitSet();
                                                                            bitSet2 = new BitSet();
                                                                            eVar = new q.e();
                                                                            if (z9Var != null) {
                                                                                while (r3.hasNext()) {
                                                                                    if (m9Var.t()) {
                                                                                        z9 z9Var7 = z9Var;
                                                                                        Integer numValueOf10 = Integer.valueOf(m9Var.u());
                                                                                        if (m9Var.v()) {
                                                                                            lValueOf = Long.valueOf(m9Var.w());
                                                                                        } else {
                                                                                            lValueOf = null;
                                                                                        }
                                                                                        eVar.put(numValueOf10, lValueOf);
                                                                                        z9Var = z9Var7;
                                                                                    }
                                                                                }
                                                                            }
                                                                            z9Var2 = z9Var;
                                                                            eVar2 = new q.e();
                                                                            if (z9Var2 != null) {
                                                                                it = z9Var2.z().iterator();
                                                                                while (it.hasNext()) {
                                                                                    baVar = (ba) it.next();
                                                                                    if (!baVar.t()) {
                                                                                    }
                                                                                }
                                                                            }
                                                                            Map map13 = map5;
                                                                            if (z9Var2 != null) {
                                                                                i4 = 0;
                                                                                while (i4 < z9Var2.u() * 64) {
                                                                                    if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.t(), i4)) {
                                                                                        z11 = zK;
                                                                                        j1Var.c().F().g("Filter already evaluated. audience ID, filter ID", num4, Integer.valueOf(i4));
                                                                                        bitSet2.set(i4);
                                                                                        if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.v(), i4)) {
                                                                                            bitSet.set(i4);
                                                                                        }
                                                                                        i4++;
                                                                                        zK = z11;
                                                                                    } else {
                                                                                        z11 = zK;
                                                                                    }
                                                                                    eVar.remove(Integer.valueOf(i4));
                                                                                    i4++;
                                                                                    zK = z11;
                                                                                }
                                                                            }
                                                                            boolean z14 = zK;
                                                                            z9 z9Var8 = (z9) map4.get(num4);
                                                                            if (zK2) {
                                                                                while (r2.hasNext()) {
                                                                                    int iU3 = c8Var2.u();
                                                                                    Integer num8 = num4;
                                                                                    jLongValue = this.D.longValue() / 1000;
                                                                                    if (c8Var2.C()) {
                                                                                        jLongValue = this.C.longValue() / 1000;
                                                                                    }
                                                                                    numValueOf = Integer.valueOf(iU3);
                                                                                    if (eVar.containsKey(numValueOf)) {
                                                                                        eVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                                    }
                                                                                    if (eVar2.containsKey(numValueOf)) {
                                                                                        eVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                                    }
                                                                                    num4 = num8;
                                                                                }
                                                                            }
                                                                            this.f35400f.put(num4, new h4(this, this.f35398d, z9Var8, bitSet, bitSet2, eVar, eVar2));
                                                                            map = map;
                                                                            zK = z14;
                                                                            map4 = map4;
                                                                            zK2 = zK2;
                                                                            str3 = str3;
                                                                            map5 = map13;
                                                                        }
                                                                        str5 = str4;
                                                                    }
                                                                    str7 = str2;
                                                                    String str19 = str3;
                                                                    ?? r112 = obj2;
                                                                    if (!list.isEmpty()) {
                                                                        gVar = new rc.g(this);
                                                                        eVar6 = new q.e();
                                                                        while (r17.hasNext()) {
                                                                            o9VarA = gVar.a(o9Var, this.f35398d);
                                                                            if (o9VarA != null) {
                                                                                rVarJ0 = z3Var.g0().j0(this.f35398d, o9Var, o9VarA.y());
                                                                                z3Var.g0().a0("events", rVarJ0);
                                                                                if (z2) {
                                                                                    j = rVarJ0.f35705c;
                                                                                    strY = o9VarA.y();
                                                                                    map8 = (Map) eVar6.get(strY);
                                                                                    if (map8 == null) {
                                                                                        m mVarG7 = z3Var.g0();
                                                                                        j1 j1Var9 = (j1) mVarG7.f20791a;
                                                                                        str11 = this.f35398d;
                                                                                        mVarG7.y();
                                                                                        mVarG7.x();
                                                                                        w8.z.e(str11);
                                                                                        w8.z.e(strY);
                                                                                        eVar7 = new q.e();
                                                                                        Query = mVarG7.q0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strY}, null, null, null);
                                                                                        if (Query.moveToFirst()) {
                                                                                            str12 = str11;
                                                                                            Query = Query;
                                                                                            r46 = list;
                                                                                            while (true) {
                                                                                                c8 c8Var6 = (c8) ((b8) b4.k0(c8.F(), Query.getBlob(1))).f();
                                                                                                numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                                                list6 = (List) eVar7.get(numValueOf6);
                                                                                                if (list6 == null) {
                                                                                                    r46 = Query;
                                                                                                    arrayList4 = new ArrayList();
                                                                                                    eVar7.put(numValueOf6, arrayList4);
                                                                                                    r48 = r46;
                                                                                                } else {
                                                                                                    r48 = Query;
                                                                                                    arrayList4 = list6;
                                                                                                }
                                                                                                arrayList4.add(c8Var6);
                                                                                                r47 = r48;
                                                                                                if (!r47.moveToNext()) {
                                                                                                    break;
                                                                                                    break;
                                                                                                }
                                                                                                Query = r47;
                                                                                                r46 = r47;
                                                                                            }
                                                                                            r47.close();
                                                                                            map8 = eVar7;
                                                                                            r43 = r47;
                                                                                        } else {
                                                                                            ?? r410 = Query;
                                                                                            map8 = Collections.EMPTY_MAP;
                                                                                            r410.close();
                                                                                            r43 = r410;
                                                                                        }
                                                                                        eVar6.put(strY, map8);
                                                                                        list = r43;
                                                                                    } else {
                                                                                        list = list;
                                                                                    }
                                                                                    while (r19.hasNext()) {
                                                                                        iIntValue2 = num6.intValue();
                                                                                        if (this.f35399e.contains(num6)) {
                                                                                            j1Var.c().F().f(num6, "Skipping failed audience ID");
                                                                                        } else {
                                                                                            it8 = ((List) map8.get(num6)).iterator();
                                                                                            zA = true;
                                                                                            while (true) {
                                                                                                if (!it8.hasNext()) {
                                                                                                    map9 = map8;
                                                                                                    gVar2 = gVar;
                                                                                                    num3 = num6;
                                                                                                    break;
                                                                                                }
                                                                                                c8 c8Var7 = (c8) it8.next();
                                                                                                gVar2 = gVar;
                                                                                                num3 = num6;
                                                                                                map9 = map8;
                                                                                                bVar2 = new b(this, this.f35398d, iIntValue2, c8Var7, 0);
                                                                                                Long l16 = this.C;
                                                                                                Long l17 = this.D;
                                                                                                iU = c8Var7.u();
                                                                                                h4Var = (h4) this.f35400f.get(num3);
                                                                                                if (h4Var == null) {
                                                                                                    z12 = false;
                                                                                                } else {
                                                                                                    z12 = h4Var.f35572d.get(iU);
                                                                                                }
                                                                                                zA = bVar2.a(l16, l17, o9VarA, j, rVarJ0, z12);
                                                                                                if (!zA) {
                                                                                                    this.f35399e.add(num3);
                                                                                                    break;
                                                                                                }
                                                                                                D(num3).a(bVar2);
                                                                                                num6 = num3;
                                                                                                map8 = map9;
                                                                                                gVar = gVar2;
                                                                                            }
                                                                                            if (!zA) {
                                                                                                this.f35399e.add(num3);
                                                                                            }
                                                                                            gVar = gVar2;
                                                                                            map8 = map9;
                                                                                        }
                                                                                    }
                                                                                } else {
                                                                                    continue;
                                                                                }
                                                                            }
                                                                        }
                                                                    }
                                                                    if (!z2) {
                                                                        return new ArrayList();
                                                                    }
                                                                    if (!list2.isEmpty()) {
                                                                        q.e eVar11 = new q.e();
                                                                        it4 = list2.iterator();
                                                                        uVar = eVar11;
                                                                        while (it4.hasNext()) {
                                                                            fa faVar2 = (fa) it4.next();
                                                                            strV = faVar2.v();
                                                                            map6 = (Map) uVar.get(strV);
                                                                            if (map6 == null) {
                                                                                m mVarG8 = z3Var.g0();
                                                                                j1Var4 = (j1) mVarG8.f20791a;
                                                                                str9 = this.f35398d;
                                                                                mVarG8.y();
                                                                                mVarG8.x();
                                                                                w8.z.e(str9);
                                                                                w8.z.e(strV);
                                                                                eVar5 = new q.e();
                                                                                cursorQuery2 = mVarG8.q0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strV}, null, null, null);
                                                                                if (cursorQuery2.moveToFirst()) {
                                                                                    it5 = it4;
                                                                                    while (true) {
                                                                                        i8 i8Var3 = (i8) ((h8) b4.k0(i8.B(), cursorQuery2.getBlob(1))).f();
                                                                                        numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                        list5 = (List) eVar5.get(numValueOf5);
                                                                                        if (list5 == null) {
                                                                                            j1Var5 = j1Var4;
                                                                                            arrayList3 = new ArrayList();
                                                                                            eVar5.put(numValueOf5, arrayList3);
                                                                                        } else {
                                                                                            j1Var5 = j1Var4;
                                                                                            arrayList3 = list5;
                                                                                        }
                                                                                        arrayList3.add(i8Var3);
                                                                                        str10 = str9;
                                                                                        if (!cursorQuery2.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        j1Var4 = j1Var5;
                                                                                        str9 = str10;
                                                                                    }
                                                                                    cursorQuery2.close();
                                                                                    map6 = eVar5;
                                                                                } else {
                                                                                    it5 = it4;
                                                                                    map6 = Collections.EMPTY_MAP;
                                                                                    cursorQuery2.close();
                                                                                }
                                                                                uVar.put(strV, map6);
                                                                            } else {
                                                                                it5 = it4;
                                                                            }
                                                                            it6 = map6.keySet().iterator();
                                                                            uVar2 = uVar;
                                                                            while (it6.hasNext()) {
                                                                                num2 = (Integer) it6.next();
                                                                                iIntValue = num2.intValue();
                                                                                if (this.f35399e.contains(num2)) {
                                                                                    j1Var.c().F().f(num2, "Skipping failed audience ID");
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                it7 = ((List) map6.get(num2)).iterator();
                                                                                zB = true;
                                                                                uVar3 = uVar2;
                                                                                while (true) {
                                                                                    if (it7.hasNext()) {
                                                                                        i8Var = (i8) it7.next();
                                                                                        map7 = map6;
                                                                                        if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                                                            xs xsVarF4 = j1Var.c().F();
                                                                                            if (i8Var.t()) {
                                                                                                numValueOf4 = Integer.valueOf(i8Var.u());
                                                                                            } else {
                                                                                                numValueOf4 = null;
                                                                                            }
                                                                                            xsVarF4.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                                                            j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                                                                        }
                                                                                        if (i8Var.t()) {
                                                                                        }
                                                                                        xs xsVarD4 = j1Var.c().D();
                                                                                        s0 s0VarG4 = t0.G(this.f35398d);
                                                                                        if (i8Var.t()) {
                                                                                            numValueOf3 = Integer.valueOf(i8Var.u());
                                                                                        } else {
                                                                                            numValueOf3 = null;
                                                                                        }
                                                                                        xsVarD4.g("Invalid property filter ID. appId, id", s0VarG4, String.valueOf(numValueOf3));
                                                                                        this.f35399e.add(num2);
                                                                                        map6 = map7;
                                                                                        uVar2 = uVar3;
                                                                                        it6 = it6;
                                                                                    } else {
                                                                                        map7 = map6;
                                                                                        uVar3 = uVar3;
                                                                                        it6 = it6;
                                                                                    }
                                                                                    if (!zB) {
                                                                                        this.f35399e.add(num2);
                                                                                    }
                                                                                    map6 = map7;
                                                                                    uVar2 = uVar3;
                                                                                    it6 = it6;
                                                                                    D(num2).a(bVar);
                                                                                    iIntValue = i10;
                                                                                    map6 = map7;
                                                                                    uVar3 = uVar3;
                                                                                    it6 = it6;
                                                                                }
                                                                            }
                                                                            it4 = it5;
                                                                            uVar = uVar2;
                                                                        }
                                                                    }
                                                                    arrayList2 = new ArrayList();
                                                                    q.b<Integer> bVar4 = (q.b) this.f35400f.keySet();
                                                                    bVar4.removeAll(this.f35399e);
                                                                    while (r3.hasNext()) {
                                                                        int iIntValue4 = num7.intValue();
                                                                        h4 h4Var3 = (h4) this.f35400f.get(num7);
                                                                        w8.z.h(h4Var3);
                                                                        g9 g9VarB2 = h4Var3.b(iIntValue4);
                                                                        arrayList2.add(g9VarB2);
                                                                        mVarG1 = z3Var.g0();
                                                                        j1Var3 = (j1) mVarG1.f20791a;
                                                                        str8 = this.f35398d;
                                                                        z9 z9VarV2 = g9VarB2.v();
                                                                        mVarG1.y();
                                                                        mVarG1.x();
                                                                        w8.z.e(str8);
                                                                        w8.z.h(z9VarV2);
                                                                        byte[] bArrA2 = z9VarV2.a();
                                                                        contentValues = new ContentValues();
                                                                        contentValues.put("app_id", str8);
                                                                        contentValues.put(str5, num7);
                                                                        contentValues.put("current_results", bArrA2);
                                                                        if (mVarG1.q0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                            j1Var3.c().B().f(t0.G(str8), "Failed to insert filter results (got -1). appId");
                                                                        }
                                                                    }
                                                                    return arrayList2;
                                                                }
                                                            }
                                                            try {
                                                                if (!cursorQuery.moveToNext()) {
                                                                    break;
                                                                }
                                                                str14 = str3;
                                                                objG = obj2;
                                                                r21 = r21;
                                                            } catch (SQLiteException e31) {
                                                                e = e31;
                                                                r17.c().B().g("Database error querying filter results. appId", t0.G(r21), e);
                                                                Map map14 = Collections.EMPTY_MAP;
                                                                if (cursorQuery != null) {
                                                                    cursorQuery.close();
                                                                }
                                                                map2 = map14;
                                                            }
                                                        } catch (SQLiteException e32) {
                                                            e = e32;
                                                            r21 = r21;
                                                            r17 = r17;
                                                            str3 = str14;
                                                            obj2 = objG;
                                                            r21 = r21;
                                                            r17.c().B().g("Database error querying filter results. appId", t0.G(r21), e);
                                                            Map map15 = Collections.EMPTY_MAP;
                                                            if (cursorQuery != null) {
                                                                cursorQuery.close();
                                                            }
                                                            map2 = map15;
                                                            if (map2.isEmpty()) {
                                                                str5 = "audience_id";
                                                                j1Var = j1Var6;
                                                            } else {
                                                                HashSet<Integer> hashSet2 = new HashSet(map2.keySet());
                                                                if (z10) {
                                                                    String str110 = this.f35398d;
                                                                    mVarG0 = z3Var.g0();
                                                                    str6 = this.f35398d;
                                                                    mVarG0.y();
                                                                    mVarG0.x();
                                                                    w8.z.e(str6);
                                                                    eVar3 = new q.e();
                                                                    cursorRawQuery = mVarG0.q0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                                    if (cursorRawQuery.moveToFirst()) {
                                                                        do {
                                                                            numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                            arrayList = (List) eVar3.get(numValueOf2);
                                                                            if (arrayList == null) {
                                                                                arrayList = new ArrayList();
                                                                                eVar3.put(numValueOf2, arrayList);
                                                                            }
                                                                            arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                                        } while (cursorRawQuery.moveToNext());
                                                                    } else {
                                                                        eVar3 = Collections.EMPTY_MAP;
                                                                    }
                                                                    cursorRawQuery.close();
                                                                    r11 = eVar3;
                                                                    w8.z.e(str110);
                                                                    eVar4 = new q.e();
                                                                    if (!map2.isEmpty()) {
                                                                        it2 = map2.keySet().iterator();
                                                                        while (it2.hasNext()) {
                                                                            num = (Integer) it2.next();
                                                                            num.getClass();
                                                                            z9Var3 = (z9) map2.get(num);
                                                                            list4 = (List) r11.get(num);
                                                                            if (list4 != null) {
                                                                            }
                                                                            r18 = r11;
                                                                            it3 = it2;
                                                                            j1Var2 = j1Var6;
                                                                            eVar4.put(num, z9Var3);
                                                                            r11 = r18;
                                                                            str15 = str15;
                                                                            it2 = it3;
                                                                            j1Var6 = j1Var2;
                                                                        }
                                                                    }
                                                                    str4 = str15;
                                                                    j1Var = j1Var6;
                                                                    map3 = eVar4;
                                                                } else {
                                                                    str4 = "audience_id";
                                                                    j1Var = j1Var6;
                                                                    map3 = map2;
                                                                }
                                                                map5 = map3;
                                                                map4 = map2;
                                                                while (r17.hasNext()) {
                                                                    num4.getClass();
                                                                    z9Var = (z9) map5.get(num4);
                                                                    bitSet = new BitSet();
                                                                    bitSet2 = new BitSet();
                                                                    eVar = new q.e();
                                                                    if (z9Var != null) {
                                                                        while (r3.hasNext()) {
                                                                            if (m9Var.t()) {
                                                                                z9 z9Var9 = z9Var;
                                                                                Integer numValueOf11 = Integer.valueOf(m9Var.u());
                                                                                if (m9Var.v()) {
                                                                                    lValueOf = Long.valueOf(m9Var.w());
                                                                                } else {
                                                                                    lValueOf = null;
                                                                                }
                                                                                eVar.put(numValueOf11, lValueOf);
                                                                                z9Var = z9Var9;
                                                                            }
                                                                        }
                                                                    }
                                                                    z9Var2 = z9Var;
                                                                    eVar2 = new q.e();
                                                                    if (z9Var2 != null) {
                                                                        it = z9Var2.z().iterator();
                                                                        while (it.hasNext()) {
                                                                            baVar = (ba) it.next();
                                                                            if (!baVar.t()) {
                                                                            }
                                                                        }
                                                                    }
                                                                    Map map16 = map5;
                                                                    if (z9Var2 != null) {
                                                                        i4 = 0;
                                                                        while (i4 < z9Var2.u() * 64) {
                                                                            if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.t(), i4)) {
                                                                                z11 = zK;
                                                                                j1Var.c().F().g("Filter already evaluated. audience ID, filter ID", num4, Integer.valueOf(i4));
                                                                                bitSet2.set(i4);
                                                                                if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.v(), i4)) {
                                                                                    bitSet.set(i4);
                                                                                }
                                                                                i4++;
                                                                                zK = z11;
                                                                            } else {
                                                                                z11 = zK;
                                                                            }
                                                                            eVar.remove(Integer.valueOf(i4));
                                                                            i4++;
                                                                            zK = z11;
                                                                        }
                                                                    }
                                                                    boolean z15 = zK;
                                                                    z9 z9Var10 = (z9) map4.get(num4);
                                                                    if (zK2) {
                                                                        while (r2.hasNext()) {
                                                                            int iU4 = c8Var2.u();
                                                                            Integer num9 = num4;
                                                                            jLongValue = this.D.longValue() / 1000;
                                                                            if (c8Var2.C()) {
                                                                                jLongValue = this.C.longValue() / 1000;
                                                                            }
                                                                            numValueOf = Integer.valueOf(iU4);
                                                                            if (eVar.containsKey(numValueOf)) {
                                                                                eVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                            }
                                                                            if (eVar2.containsKey(numValueOf)) {
                                                                                eVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                            }
                                                                            num4 = num9;
                                                                        }
                                                                    }
                                                                    this.f35400f.put(num4, new h4(this, this.f35398d, z9Var10, bitSet, bitSet2, eVar, eVar2));
                                                                    map = map;
                                                                    zK = z15;
                                                                    map4 = map4;
                                                                    zK2 = zK2;
                                                                    str3 = str3;
                                                                    map5 = map16;
                                                                }
                                                                str5 = str4;
                                                            }
                                                            str7 = str2;
                                                            String str111 = str3;
                                                            ?? r113 = obj2;
                                                            if (!list.isEmpty()) {
                                                                gVar = new rc.g(this);
                                                                eVar6 = new q.e();
                                                                while (r17.hasNext()) {
                                                                    o9VarA = gVar.a(o9Var, this.f35398d);
                                                                    if (o9VarA != null) {
                                                                        rVarJ0 = z3Var.g0().j0(this.f35398d, o9Var, o9VarA.y());
                                                                        z3Var.g0().a0("events", rVarJ0);
                                                                        if (z2) {
                                                                            j = rVarJ0.f35705c;
                                                                            strY = o9VarA.y();
                                                                            map8 = (Map) eVar6.get(strY);
                                                                            if (map8 == null) {
                                                                                m mVarG9 = z3Var.g0();
                                                                                j1 j1Var10 = (j1) mVarG9.f20791a;
                                                                                str11 = this.f35398d;
                                                                                mVarG9.y();
                                                                                mVarG9.x();
                                                                                w8.z.e(str11);
                                                                                w8.z.e(strY);
                                                                                eVar7 = new q.e();
                                                                                Query = mVarG9.q0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strY}, null, null, null);
                                                                                if (Query.moveToFirst()) {
                                                                                    str12 = str11;
                                                                                    Query = Query;
                                                                                    r46 = list;
                                                                                    while (true) {
                                                                                        c8 c8Var8 = (c8) ((b8) b4.k0(c8.F(), Query.getBlob(1))).f();
                                                                                        numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                                        list6 = (List) eVar7.get(numValueOf6);
                                                                                        if (list6 == null) {
                                                                                            r46 = Query;
                                                                                            arrayList4 = new ArrayList();
                                                                                            eVar7.put(numValueOf6, arrayList4);
                                                                                            r48 = r46;
                                                                                        } else {
                                                                                            r48 = Query;
                                                                                            arrayList4 = list6;
                                                                                        }
                                                                                        arrayList4.add(c8Var8);
                                                                                        r47 = r48;
                                                                                        if (!r47.moveToNext()) {
                                                                                            break;
                                                                                            break;
                                                                                        }
                                                                                        Query = r47;
                                                                                        r46 = r47;
                                                                                    }
                                                                                    r47.close();
                                                                                    map8 = eVar7;
                                                                                    r43 = r47;
                                                                                } else {
                                                                                    ?? r411 = Query;
                                                                                    map8 = Collections.EMPTY_MAP;
                                                                                    r411.close();
                                                                                    r43 = r411;
                                                                                }
                                                                                eVar6.put(strY, map8);
                                                                                list = r43;
                                                                            } else {
                                                                                list = list;
                                                                            }
                                                                            while (r19.hasNext()) {
                                                                                iIntValue2 = num6.intValue();
                                                                                if (this.f35399e.contains(num6)) {
                                                                                    j1Var.c().F().f(num6, "Skipping failed audience ID");
                                                                                } else {
                                                                                    it8 = ((List) map8.get(num6)).iterator();
                                                                                    zA = true;
                                                                                    while (true) {
                                                                                        if (!it8.hasNext()) {
                                                                                            map9 = map8;
                                                                                            gVar2 = gVar;
                                                                                            num3 = num6;
                                                                                            break;
                                                                                        }
                                                                                        c8 c8Var9 = (c8) it8.next();
                                                                                        gVar2 = gVar;
                                                                                        num3 = num6;
                                                                                        map9 = map8;
                                                                                        bVar2 = new b(this, this.f35398d, iIntValue2, c8Var9, 0);
                                                                                        Long l18 = this.C;
                                                                                        Long l19 = this.D;
                                                                                        iU = c8Var9.u();
                                                                                        h4Var = (h4) this.f35400f.get(num3);
                                                                                        if (h4Var == null) {
                                                                                            z12 = false;
                                                                                        } else {
                                                                                            z12 = h4Var.f35572d.get(iU);
                                                                                        }
                                                                                        zA = bVar2.a(l18, l19, o9VarA, j, rVarJ0, z12);
                                                                                        if (!zA) {
                                                                                            this.f35399e.add(num3);
                                                                                            break;
                                                                                        }
                                                                                        D(num3).a(bVar2);
                                                                                        num6 = num3;
                                                                                        map8 = map9;
                                                                                        gVar = gVar2;
                                                                                    }
                                                                                    if (!zA) {
                                                                                        this.f35399e.add(num3);
                                                                                    }
                                                                                    gVar = gVar2;
                                                                                    map8 = map9;
                                                                                }
                                                                            }
                                                                        } else {
                                                                            continue;
                                                                        }
                                                                    }
                                                                }
                                                            }
                                                            if (!z2) {
                                                                return new ArrayList();
                                                            }
                                                            if (!list2.isEmpty()) {
                                                                q.e eVar12 = new q.e();
                                                                it4 = list2.iterator();
                                                                uVar = eVar12;
                                                                while (it4.hasNext()) {
                                                                    fa faVar3 = (fa) it4.next();
                                                                    strV = faVar3.v();
                                                                    map6 = (Map) uVar.get(strV);
                                                                    if (map6 == null) {
                                                                        m mVarG10 = z3Var.g0();
                                                                        j1Var4 = (j1) mVarG10.f20791a;
                                                                        str9 = this.f35398d;
                                                                        mVarG10.y();
                                                                        mVarG10.x();
                                                                        w8.z.e(str9);
                                                                        w8.z.e(strV);
                                                                        eVar5 = new q.e();
                                                                        cursorQuery2 = mVarG10.q0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strV}, null, null, null);
                                                                        if (cursorQuery2.moveToFirst()) {
                                                                            it5 = it4;
                                                                            while (true) {
                                                                                i8 i8Var4 = (i8) ((h8) b4.k0(i8.B(), cursorQuery2.getBlob(1))).f();
                                                                                numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                                list5 = (List) eVar5.get(numValueOf5);
                                                                                if (list5 == null) {
                                                                                    j1Var5 = j1Var4;
                                                                                    arrayList3 = new ArrayList();
                                                                                    eVar5.put(numValueOf5, arrayList3);
                                                                                } else {
                                                                                    j1Var5 = j1Var4;
                                                                                    arrayList3 = list5;
                                                                                }
                                                                                arrayList3.add(i8Var4);
                                                                                str10 = str9;
                                                                                if (!cursorQuery2.moveToNext()) {
                                                                                    break;
                                                                                    break;
                                                                                }
                                                                                j1Var4 = j1Var5;
                                                                                str9 = str10;
                                                                            }
                                                                            cursorQuery2.close();
                                                                            map6 = eVar5;
                                                                        } else {
                                                                            it5 = it4;
                                                                            map6 = Collections.EMPTY_MAP;
                                                                            cursorQuery2.close();
                                                                        }
                                                                        uVar.put(strV, map6);
                                                                    } else {
                                                                        it5 = it4;
                                                                    }
                                                                    it6 = map6.keySet().iterator();
                                                                    uVar2 = uVar;
                                                                    while (it6.hasNext()) {
                                                                        num2 = (Integer) it6.next();
                                                                        iIntValue = num2.intValue();
                                                                        if (this.f35399e.contains(num2)) {
                                                                            j1Var.c().F().f(num2, "Skipping failed audience ID");
                                                                            break;
                                                                            break;
                                                                        }
                                                                        it7 = ((List) map6.get(num2)).iterator();
                                                                        zB = true;
                                                                        uVar3 = uVar2;
                                                                        while (true) {
                                                                            if (it7.hasNext()) {
                                                                                i8Var = (i8) it7.next();
                                                                                map7 = map6;
                                                                                if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                                                    xs xsVarF5 = j1Var.c().F();
                                                                                    if (i8Var.t()) {
                                                                                        numValueOf4 = Integer.valueOf(i8Var.u());
                                                                                    } else {
                                                                                        numValueOf4 = null;
                                                                                    }
                                                                                    xsVarF5.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                                                    j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                                                                }
                                                                                if (i8Var.t()) {
                                                                                }
                                                                                xs xsVarD5 = j1Var.c().D();
                                                                                s0 s0VarG5 = t0.G(this.f35398d);
                                                                                if (i8Var.t()) {
                                                                                    numValueOf3 = Integer.valueOf(i8Var.u());
                                                                                } else {
                                                                                    numValueOf3 = null;
                                                                                }
                                                                                xsVarD5.g("Invalid property filter ID. appId, id", s0VarG5, String.valueOf(numValueOf3));
                                                                                this.f35399e.add(num2);
                                                                                map6 = map7;
                                                                                uVar2 = uVar3;
                                                                                it6 = it6;
                                                                            } else {
                                                                                map7 = map6;
                                                                                uVar3 = uVar3;
                                                                                it6 = it6;
                                                                            }
                                                                            if (!zB) {
                                                                                this.f35399e.add(num2);
                                                                            }
                                                                            map6 = map7;
                                                                            uVar2 = uVar3;
                                                                            it6 = it6;
                                                                            D(num2).a(bVar);
                                                                            iIntValue = i10;
                                                                            map6 = map7;
                                                                            uVar3 = uVar3;
                                                                            it6 = it6;
                                                                        }
                                                                    }
                                                                    it4 = it5;
                                                                    uVar = uVar2;
                                                                }
                                                            }
                                                            arrayList2 = new ArrayList();
                                                            q.b<Integer> bVar5 = (q.b) this.f35400f.keySet();
                                                            bVar5.removeAll(this.f35399e);
                                                            while (r3.hasNext()) {
                                                                int iIntValue5 = num7.intValue();
                                                                h4 h4Var4 = (h4) this.f35400f.get(num7);
                                                                w8.z.h(h4Var4);
                                                                g9 g9VarB3 = h4Var4.b(iIntValue5);
                                                                arrayList2.add(g9VarB3);
                                                                mVarG1 = z3Var.g0();
                                                                j1Var3 = (j1) mVarG1.f20791a;
                                                                str8 = this.f35398d;
                                                                z9 z9VarV3 = g9VarB3.v();
                                                                mVarG1.y();
                                                                mVarG1.x();
                                                                w8.z.e(str8);
                                                                w8.z.h(z9VarV3);
                                                                byte[] bArrA3 = z9VarV3.a();
                                                                contentValues = new ContentValues();
                                                                contentValues.put("app_id", str8);
                                                                contentValues.put(str5, num7);
                                                                contentValues.put("current_results", bArrA3);
                                                                if (mVarG1.q0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                                    j1Var3.c().B().f(t0.G(str8), "Failed to insert filter results (got -1). appId");
                                                                }
                                                            }
                                                            return arrayList2;
                                                        }
                                                    }
                                                    cursorQuery.close();
                                                    obj = obj3;
                                                    r7 = r14;
                                                    map2 = eVar8;
                                                } else {
                                                    Map map17 = Collections.EMPTY_MAP;
                                                    cursorQuery.close();
                                                    map2 = map17;
                                                    str3 = "Failed to merge filter. appId";
                                                    obj2 = "Database error querying filters. appId";
                                                    obj = obj;
                                                    r7 = r7;
                                                }
                                                if (map2.isEmpty()) {
                                                    str5 = "audience_id";
                                                    j1Var = j1Var6;
                                                } else {
                                                    HashSet<Integer> hashSet3 = new HashSet(map2.keySet());
                                                    if (z10) {
                                                        String str112 = this.f35398d;
                                                        mVarG0 = z3Var.g0();
                                                        str6 = this.f35398d;
                                                        mVarG0.y();
                                                        mVarG0.x();
                                                        w8.z.e(str6);
                                                        eVar3 = new q.e();
                                                        cursorRawQuery = mVarG0.q0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                                        if (cursorRawQuery.moveToFirst()) {
                                                            do {
                                                                numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                                                arrayList = (List) eVar3.get(numValueOf2);
                                                                if (arrayList == null) {
                                                                    arrayList = new ArrayList();
                                                                    eVar3.put(numValueOf2, arrayList);
                                                                }
                                                                arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                                            } while (cursorRawQuery.moveToNext());
                                                        } else {
                                                            eVar3 = Collections.EMPTY_MAP;
                                                        }
                                                        cursorRawQuery.close();
                                                        r11 = eVar3;
                                                        w8.z.e(str112);
                                                        eVar4 = new q.e();
                                                        if (!map2.isEmpty()) {
                                                            it2 = map2.keySet().iterator();
                                                            while (it2.hasNext()) {
                                                                num = (Integer) it2.next();
                                                                num.getClass();
                                                                z9Var3 = (z9) map2.get(num);
                                                                list4 = (List) r11.get(num);
                                                                if (list4 != null) {
                                                                }
                                                                r18 = r11;
                                                                it3 = it2;
                                                                j1Var2 = j1Var6;
                                                                eVar4.put(num, z9Var3);
                                                                r11 = r18;
                                                                str15 = str15;
                                                                it2 = it3;
                                                                j1Var6 = j1Var2;
                                                            }
                                                        }
                                                        str4 = str15;
                                                        j1Var = j1Var6;
                                                        map3 = eVar4;
                                                    } else {
                                                        str4 = "audience_id";
                                                        j1Var = j1Var6;
                                                        map3 = map2;
                                                    }
                                                    map5 = map3;
                                                    map4 = map2;
                                                    while (r17.hasNext()) {
                                                        num4.getClass();
                                                        z9Var = (z9) map5.get(num4);
                                                        bitSet = new BitSet();
                                                        bitSet2 = new BitSet();
                                                        eVar = new q.e();
                                                        if (z9Var != null) {
                                                            while (r3.hasNext()) {
                                                                if (m9Var.t()) {
                                                                    z9 z9Var11 = z9Var;
                                                                    Integer numValueOf12 = Integer.valueOf(m9Var.u());
                                                                    if (m9Var.v()) {
                                                                        lValueOf = Long.valueOf(m9Var.w());
                                                                    } else {
                                                                        lValueOf = null;
                                                                    }
                                                                    eVar.put(numValueOf12, lValueOf);
                                                                    z9Var = z9Var11;
                                                                }
                                                            }
                                                        }
                                                        z9Var2 = z9Var;
                                                        eVar2 = new q.e();
                                                        if (z9Var2 != null) {
                                                            it = z9Var2.z().iterator();
                                                            while (it.hasNext()) {
                                                                baVar = (ba) it.next();
                                                                if (!baVar.t()) {
                                                                }
                                                            }
                                                        }
                                                        Map map18 = map5;
                                                        if (z9Var2 != null) {
                                                            i4 = 0;
                                                            while (i4 < z9Var2.u() * 64) {
                                                                if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.t(), i4)) {
                                                                    z11 = zK;
                                                                    j1Var.c().F().g("Filter already evaluated. audience ID, filter ID", num4, Integer.valueOf(i4));
                                                                    bitSet2.set(i4);
                                                                    if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.v(), i4)) {
                                                                        bitSet.set(i4);
                                                                    }
                                                                    i4++;
                                                                    zK = z11;
                                                                } else {
                                                                    z11 = zK;
                                                                }
                                                                eVar.remove(Integer.valueOf(i4));
                                                                i4++;
                                                                zK = z11;
                                                            }
                                                        }
                                                        boolean z16 = zK;
                                                        z9 z9Var12 = (z9) map4.get(num4);
                                                        if (zK2) {
                                                            while (r2.hasNext()) {
                                                                int iU5 = c8Var2.u();
                                                                Integer num10 = num4;
                                                                jLongValue = this.D.longValue() / 1000;
                                                                if (c8Var2.C()) {
                                                                    jLongValue = this.C.longValue() / 1000;
                                                                }
                                                                numValueOf = Integer.valueOf(iU5);
                                                                if (eVar.containsKey(numValueOf)) {
                                                                    eVar.put(numValueOf, Long.valueOf(jLongValue));
                                                                }
                                                                if (eVar2.containsKey(numValueOf)) {
                                                                    eVar2.put(numValueOf, Long.valueOf(jLongValue));
                                                                }
                                                                num4 = num10;
                                                            }
                                                        }
                                                        this.f35400f.put(num4, new h4(this, this.f35398d, z9Var12, bitSet, bitSet2, eVar, eVar2));
                                                        map = map;
                                                        zK = z16;
                                                        map4 = map4;
                                                        zK2 = zK2;
                                                        str3 = str3;
                                                        map5 = map18;
                                                    }
                                                    str5 = str4;
                                                }
                                                str7 = str2;
                                                String str113 = str3;
                                                ?? r114 = obj2;
                                                if (!list.isEmpty()) {
                                                    gVar = new rc.g(this);
                                                    eVar6 = new q.e();
                                                    while (r17.hasNext()) {
                                                        o9VarA = gVar.a(o9Var, this.f35398d);
                                                        if (o9VarA != null) {
                                                            rVarJ0 = z3Var.g0().j0(this.f35398d, o9Var, o9VarA.y());
                                                            z3Var.g0().a0("events", rVarJ0);
                                                            if (z2) {
                                                                j = rVarJ0.f35705c;
                                                                strY = o9VarA.y();
                                                                map8 = (Map) eVar6.get(strY);
                                                                if (map8 == null) {
                                                                    m mVarG11 = z3Var.g0();
                                                                    j1 j1Var11 = (j1) mVarG11.f20791a;
                                                                    str11 = this.f35398d;
                                                                    mVarG11.y();
                                                                    mVarG11.x();
                                                                    w8.z.e(str11);
                                                                    w8.z.e(strY);
                                                                    eVar7 = new q.e();
                                                                    Query = mVarG11.q0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strY}, null, null, null);
                                                                    if (Query.moveToFirst()) {
                                                                        str12 = str11;
                                                                        Query = Query;
                                                                        r46 = list;
                                                                        while (true) {
                                                                            c8 c8Var10 = (c8) ((b8) b4.k0(c8.F(), Query.getBlob(1))).f();
                                                                            numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                                            list6 = (List) eVar7.get(numValueOf6);
                                                                            if (list6 == null) {
                                                                                r46 = Query;
                                                                                arrayList4 = new ArrayList();
                                                                                eVar7.put(numValueOf6, arrayList4);
                                                                                r48 = r46;
                                                                            } else {
                                                                                r48 = Query;
                                                                                arrayList4 = list6;
                                                                            }
                                                                            arrayList4.add(c8Var10);
                                                                            r47 = r48;
                                                                            if (!r47.moveToNext()) {
                                                                                break;
                                                                                break;
                                                                            }
                                                                            Query = r47;
                                                                            r46 = r47;
                                                                        }
                                                                        r47.close();
                                                                        map8 = eVar7;
                                                                        r43 = r47;
                                                                    } else {
                                                                        ?? r412 = Query;
                                                                        map8 = Collections.EMPTY_MAP;
                                                                        r412.close();
                                                                        r43 = r412;
                                                                    }
                                                                    eVar6.put(strY, map8);
                                                                    list = r43;
                                                                } else {
                                                                    list = list;
                                                                }
                                                                while (r19.hasNext()) {
                                                                    iIntValue2 = num6.intValue();
                                                                    if (this.f35399e.contains(num6)) {
                                                                        j1Var.c().F().f(num6, "Skipping failed audience ID");
                                                                    } else {
                                                                        it8 = ((List) map8.get(num6)).iterator();
                                                                        zA = true;
                                                                        while (true) {
                                                                            if (!it8.hasNext()) {
                                                                                map9 = map8;
                                                                                gVar2 = gVar;
                                                                                num3 = num6;
                                                                                break;
                                                                            }
                                                                            c8 c8Var11 = (c8) it8.next();
                                                                            gVar2 = gVar;
                                                                            num3 = num6;
                                                                            map9 = map8;
                                                                            bVar2 = new b(this, this.f35398d, iIntValue2, c8Var11, 0);
                                                                            Long l110 = this.C;
                                                                            Long l111 = this.D;
                                                                            iU = c8Var11.u();
                                                                            h4Var = (h4) this.f35400f.get(num3);
                                                                            if (h4Var == null) {
                                                                                z12 = false;
                                                                            } else {
                                                                                z12 = h4Var.f35572d.get(iU);
                                                                            }
                                                                            zA = bVar2.a(l110, l111, o9VarA, j, rVarJ0, z12);
                                                                            if (!zA) {
                                                                                this.f35399e.add(num3);
                                                                                break;
                                                                            }
                                                                            D(num3).a(bVar2);
                                                                            num6 = num3;
                                                                            map8 = map9;
                                                                            gVar = gVar2;
                                                                        }
                                                                        if (!zA) {
                                                                            this.f35399e.add(num3);
                                                                        }
                                                                        gVar = gVar2;
                                                                        map8 = map9;
                                                                    }
                                                                }
                                                            } else {
                                                                continue;
                                                            }
                                                        }
                                                    }
                                                }
                                                if (!z2) {
                                                    return new ArrayList();
                                                }
                                                if (!list2.isEmpty()) {
                                                    q.e eVar13 = new q.e();
                                                    it4 = list2.iterator();
                                                    uVar = eVar13;
                                                    while (it4.hasNext()) {
                                                        fa faVar4 = (fa) it4.next();
                                                        strV = faVar4.v();
                                                        map6 = (Map) uVar.get(strV);
                                                        if (map6 == null) {
                                                            m mVarG12 = z3Var.g0();
                                                            j1Var4 = (j1) mVarG12.f20791a;
                                                            str9 = this.f35398d;
                                                            mVarG12.y();
                                                            mVarG12.x();
                                                            w8.z.e(str9);
                                                            w8.z.e(strV);
                                                            eVar5 = new q.e();
                                                            cursorQuery2 = mVarG12.q0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strV}, null, null, null);
                                                            if (cursorQuery2.moveToFirst()) {
                                                                it5 = it4;
                                                                while (true) {
                                                                    i8 i8Var5 = (i8) ((h8) b4.k0(i8.B(), cursorQuery2.getBlob(1))).f();
                                                                    numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                                                    list5 = (List) eVar5.get(numValueOf5);
                                                                    if (list5 == null) {
                                                                        j1Var5 = j1Var4;
                                                                        arrayList3 = new ArrayList();
                                                                        eVar5.put(numValueOf5, arrayList3);
                                                                    } else {
                                                                        j1Var5 = j1Var4;
                                                                        arrayList3 = list5;
                                                                    }
                                                                    arrayList3.add(i8Var5);
                                                                    str10 = str9;
                                                                    if (!cursorQuery2.moveToNext()) {
                                                                        break;
                                                                        break;
                                                                    }
                                                                    j1Var4 = j1Var5;
                                                                    str9 = str10;
                                                                }
                                                                cursorQuery2.close();
                                                                map6 = eVar5;
                                                            } else {
                                                                it5 = it4;
                                                                map6 = Collections.EMPTY_MAP;
                                                                cursorQuery2.close();
                                                            }
                                                            uVar.put(strV, map6);
                                                        } else {
                                                            it5 = it4;
                                                        }
                                                        it6 = map6.keySet().iterator();
                                                        uVar2 = uVar;
                                                        while (it6.hasNext()) {
                                                            num2 = (Integer) it6.next();
                                                            iIntValue = num2.intValue();
                                                            if (this.f35399e.contains(num2)) {
                                                                j1Var.c().F().f(num2, "Skipping failed audience ID");
                                                                break;
                                                                break;
                                                            }
                                                            it7 = ((List) map6.get(num2)).iterator();
                                                            zB = true;
                                                            uVar3 = uVar2;
                                                            while (true) {
                                                                if (it7.hasNext()) {
                                                                    i8Var = (i8) it7.next();
                                                                    map7 = map6;
                                                                    if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                                        xs xsVarF6 = j1Var.c().F();
                                                                        if (i8Var.t()) {
                                                                            numValueOf4 = Integer.valueOf(i8Var.u());
                                                                        } else {
                                                                            numValueOf4 = null;
                                                                        }
                                                                        xsVarF6.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                                        j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                                                    }
                                                                    if (i8Var.t()) {
                                                                    }
                                                                    xs xsVarD6 = j1Var.c().D();
                                                                    s0 s0VarG6 = t0.G(this.f35398d);
                                                                    if (i8Var.t()) {
                                                                        numValueOf3 = Integer.valueOf(i8Var.u());
                                                                    } else {
                                                                        numValueOf3 = null;
                                                                    }
                                                                    xsVarD6.g("Invalid property filter ID. appId, id", s0VarG6, String.valueOf(numValueOf3));
                                                                    this.f35399e.add(num2);
                                                                    map6 = map7;
                                                                    uVar2 = uVar3;
                                                                    it6 = it6;
                                                                } else {
                                                                    map7 = map6;
                                                                    uVar3 = uVar3;
                                                                    it6 = it6;
                                                                }
                                                                if (!zB) {
                                                                    this.f35399e.add(num2);
                                                                }
                                                                map6 = map7;
                                                                uVar2 = uVar3;
                                                                it6 = it6;
                                                                D(num2).a(bVar);
                                                                iIntValue = i10;
                                                                map6 = map7;
                                                                uVar3 = uVar3;
                                                                it6 = it6;
                                                            }
                                                        }
                                                        it4 = it5;
                                                        uVar = uVar2;
                                                    }
                                                }
                                                arrayList2 = new ArrayList();
                                                q.b<Integer> bVar6 = (q.b) this.f35400f.keySet();
                                                bVar6.removeAll(this.f35399e);
                                                while (r3.hasNext()) {
                                                    int iIntValue6 = num7.intValue();
                                                    h4 h4Var5 = (h4) this.f35400f.get(num7);
                                                    w8.z.h(h4Var5);
                                                    g9 g9VarB4 = h4Var5.b(iIntValue6);
                                                    arrayList2.add(g9VarB4);
                                                    mVarG1 = z3Var.g0();
                                                    j1Var3 = (j1) mVarG1.f20791a;
                                                    str8 = this.f35398d;
                                                    z9 z9VarV4 = g9VarB4.v();
                                                    mVarG1.y();
                                                    mVarG1.x();
                                                    w8.z.e(str8);
                                                    w8.z.h(z9VarV4);
                                                    byte[] bArrA4 = z9VarV4.a();
                                                    contentValues = new ContentValues();
                                                    contentValues.put("app_id", str8);
                                                    contentValues.put(str5, num7);
                                                    contentValues.put("current_results", bArrA4);
                                                    if (mVarG1.q0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                                        j1Var3.c().B().f(t0.G(str8), "Failed to insert filter results (got -1). appId");
                                                    }
                                                }
                                                return arrayList2;
                                            }
                                        }
                                        r111.close();
                                        map = eVar9;
                                    } else {
                                        str2 = "data";
                                        Query2.close();
                                    }
                                } catch (Throwable th13) {
                                    th = th13;
                                    r19 = Query2;
                                }
                            } catch (SQLiteException e33) {
                                e = e33;
                                str2 = "data";
                            }
                        } catch (SQLiteException e34) {
                            e = e34;
                            str2 = "data";
                            r15 = 0;
                        } catch (Throwable th14) {
                            th = th14;
                            r15 = 0;
                        }
                        m mVarG13 = z3Var.g0();
                        obj = (j1) mVarG13.f20791a;
                        r7 = this.f35398d;
                        mVarG13.y();
                        mVarG13.x();
                        w8.z.e(r7);
                        cursorQuery = mVarG13.q0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r7}, null, null, null);
                        if (cursorQuery.moveToFirst()) {
                            Map map19 = Collections.EMPTY_MAP;
                            cursorQuery.close();
                            map2 = map19;
                            str3 = "Failed to merge filter. appId";
                            obj2 = "Database error querying filters. appId";
                            obj = obj;
                            r7 = r7;
                        } else {
                            eVar8 = new q.e();
                            r17 = obj;
                            r21 = r7;
                            while (true) {
                                i11 = cursorQuery.getInt(0);
                                z9 z9Var13 = (z9) ((y9) b4.k0(z9.B(), cursorQuery.getBlob(1))).f();
                                Object objValueOf2 = Integer.valueOf(i11);
                                eVar8.put(objValueOf2, z9Var13);
                                str3 = str14;
                                obj2 = objG;
                                obj3 = objValueOf2;
                                r14 = r21;
                                if (!cursorQuery.moveToNext()) {
                                    break;
                                    break;
                                }
                                str14 = str3;
                                objG = obj2;
                                r21 = r21;
                            }
                            cursorQuery.close();
                            obj = obj3;
                            r7 = r14;
                            map2 = eVar8;
                        }
                        if (map2.isEmpty()) {
                            str5 = "audience_id";
                            j1Var = j1Var6;
                        } else {
                            HashSet<Integer> hashSet4 = new HashSet(map2.keySet());
                            if (z10) {
                                String str114 = this.f35398d;
                                mVarG0 = z3Var.g0();
                                str6 = this.f35398d;
                                mVarG0.y();
                                mVarG0.x();
                                w8.z.e(str6);
                                eVar3 = new q.e();
                                cursorRawQuery = mVarG0.q0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                                if (cursorRawQuery.moveToFirst()) {
                                    do {
                                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                                        arrayList = (List) eVar3.get(numValueOf2);
                                        if (arrayList == null) {
                                            arrayList = new ArrayList();
                                            eVar3.put(numValueOf2, arrayList);
                                        }
                                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                                    } while (cursorRawQuery.moveToNext());
                                } else {
                                    eVar3 = Collections.EMPTY_MAP;
                                }
                                cursorRawQuery.close();
                                r11 = eVar3;
                                w8.z.e(str114);
                                eVar4 = new q.e();
                                if (!map2.isEmpty()) {
                                    it2 = map2.keySet().iterator();
                                    while (it2.hasNext()) {
                                        num = (Integer) it2.next();
                                        num.getClass();
                                        z9Var3 = (z9) map2.get(num);
                                        list4 = (List) r11.get(num);
                                        if (list4 != null || list4.isEmpty()) {
                                            r18 = r11;
                                            it3 = it2;
                                            j1Var2 = j1Var6;
                                            eVar4.put(num, z9Var3);
                                            r11 = r18;
                                            str15 = str15;
                                            it2 = it3;
                                            j1Var6 = j1Var2;
                                        } else {
                                            ?? r115 = r11;
                                            it3 = it2;
                                            List listG0 = z3Var.j0().g0((com.google.android.gms.internal.measurement.o1) z9Var3.v(), list4);
                                            if (listG0.isEmpty()) {
                                                r11 = r115;
                                                it2 = it3;
                                            } else {
                                                y9 y9Var = (y9) z9Var3.k();
                                                y9Var.j();
                                                y9Var.c();
                                                ((z9) y9Var.f17106b).F(listG0);
                                                List listG1 = z3Var.j0().g0((com.google.android.gms.internal.measurement.o1) z9Var3.t(), list4);
                                                y9Var.i();
                                                y9Var.c();
                                                ((z9) y9Var.f17106b).D(listG1);
                                                ArrayList arrayList6 = new ArrayList();
                                                Iterator it10 = z9Var3.x().iterator();
                                                while (it10.hasNext()) {
                                                    Iterator it11 = it10;
                                                    m9 m9Var2 = (m9) it10.next();
                                                    j1 j1Var12 = j1Var6;
                                                    if (!list4.contains(Integer.valueOf(m9Var2.u()))) {
                                                        arrayList6.add(m9Var2);
                                                    }
                                                    it10 = it11;
                                                    j1Var6 = j1Var12;
                                                }
                                                j1Var2 = j1Var6;
                                                y9Var.l();
                                                y9Var.c();
                                                ((z9) y9Var.f17106b).H(arrayList6);
                                                ArrayList arrayList7 = new ArrayList();
                                                for (ba baVar2 : z9Var3.z()) {
                                                    if (!list4.contains(Integer.valueOf(baVar2.u()))) {
                                                        arrayList7.add(baVar2);
                                                    }
                                                }
                                                y9Var.m();
                                                y9Var.c();
                                                ((z9) y9Var.f17106b).J(arrayList7);
                                                eVar4.put(num, (z9) y9Var.f());
                                                r18 = r115;
                                                r11 = r18;
                                                str15 = str15;
                                                it2 = it3;
                                                j1Var6 = j1Var2;
                                            }
                                        }
                                    }
                                }
                                str4 = str15;
                                j1Var = j1Var6;
                                map3 = eVar4;
                            } else {
                                str4 = "audience_id";
                                j1Var = j1Var6;
                                map3 = map2;
                            }
                            map5 = map3;
                            map4 = map2;
                            while (r17.hasNext()) {
                                num4.getClass();
                                z9Var = (z9) map5.get(num4);
                                bitSet = new BitSet();
                                bitSet2 = new BitSet();
                                eVar = new q.e();
                                if (z9Var != null && z9Var.y() != 0) {
                                    while (r3.hasNext()) {
                                        if (m9Var.t()) {
                                            z9 z9Var14 = z9Var;
                                            Integer numValueOf13 = Integer.valueOf(m9Var.u());
                                            if (m9Var.v()) {
                                                lValueOf = Long.valueOf(m9Var.w());
                                            } else {
                                                lValueOf = null;
                                            }
                                            eVar.put(numValueOf13, lValueOf);
                                            z9Var = z9Var14;
                                        }
                                    }
                                }
                                z9Var2 = z9Var;
                                eVar2 = new q.e();
                                if (z9Var2 != null && z9Var2.A() != 0) {
                                    it = z9Var2.z().iterator();
                                    while (it.hasNext()) {
                                        baVar = (ba) it.next();
                                        if (!baVar.t() && baVar.w() > 0) {
                                            eVar2.put(Integer.valueOf(baVar.u()), Long.valueOf(baVar.x(baVar.w() - 1)));
                                            it = it;
                                            map5 = map5;
                                        }
                                    }
                                }
                                Map map110 = map5;
                                if (z9Var2 != null) {
                                    i4 = 0;
                                    while (i4 < z9Var2.u() * 64) {
                                        if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.t(), i4)) {
                                            z11 = zK;
                                            j1Var.c().F().g("Filter already evaluated. audience ID, filter ID", num4, Integer.valueOf(i4));
                                            bitSet2.set(i4);
                                            if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.v(), i4)) {
                                                bitSet.set(i4);
                                            }
                                            i4++;
                                            zK = z11;
                                        } else {
                                            z11 = zK;
                                        }
                                        eVar.remove(Integer.valueOf(i4));
                                        i4++;
                                        zK = z11;
                                    }
                                }
                                boolean z17 = zK;
                                z9 z9Var15 = (z9) map4.get(num4);
                                if (zK2 && z17 && (list3 = (List) map.get(num4)) != null && this.D != null && this.C != null) {
                                    while (r2.hasNext()) {
                                        int iU6 = c8Var2.u();
                                        Integer num11 = num4;
                                        jLongValue = this.D.longValue() / 1000;
                                        if (c8Var2.C()) {
                                            jLongValue = this.C.longValue() / 1000;
                                        }
                                        numValueOf = Integer.valueOf(iU6);
                                        if (eVar.containsKey(numValueOf)) {
                                            eVar.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        if (eVar2.containsKey(numValueOf)) {
                                            eVar2.put(numValueOf, Long.valueOf(jLongValue));
                                        }
                                        num4 = num11;
                                    }
                                }
                                this.f35400f.put(num4, new h4(this, this.f35398d, z9Var15, bitSet, bitSet2, eVar, eVar2));
                                map = map;
                                zK = z17;
                                map4 = map4;
                                zK2 = zK2;
                                str3 = str3;
                                map5 = map110;
                            }
                            str5 = str4;
                        }
                        str7 = str2;
                        String str115 = str3;
                        ?? r116 = obj2;
                        if (!list.isEmpty()) {
                            gVar = new rc.g(this);
                            eVar6 = new q.e();
                            while (r17.hasNext()) {
                                o9VarA = gVar.a(o9Var, this.f35398d);
                                if (o9VarA != null) {
                                    rVarJ0 = z3Var.g0().j0(this.f35398d, o9Var, o9VarA.y());
                                    z3Var.g0().a0("events", rVarJ0);
                                    if (z2) {
                                        j = rVarJ0.f35705c;
                                        strY = o9VarA.y();
                                        map8 = (Map) eVar6.get(strY);
                                        if (map8 == null) {
                                            m mVarG14 = z3Var.g0();
                                            j1 j1Var13 = (j1) mVarG14.f20791a;
                                            str11 = this.f35398d;
                                            mVarG14.y();
                                            mVarG14.x();
                                            w8.z.e(str11);
                                            w8.z.e(strY);
                                            eVar7 = new q.e();
                                            Query = mVarG14.q0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strY}, null, null, null);
                                            if (Query.moveToFirst()) {
                                                str12 = str11;
                                                Query = Query;
                                                r46 = list;
                                                while (true) {
                                                    c8 c8Var12 = (c8) ((b8) b4.k0(c8.F(), Query.getBlob(1))).f();
                                                    numValueOf6 = Integer.valueOf(Query.getInt(0));
                                                    list6 = (List) eVar7.get(numValueOf6);
                                                    if (list6 == null) {
                                                        r46 = Query;
                                                        arrayList4 = new ArrayList();
                                                        eVar7.put(numValueOf6, arrayList4);
                                                        r48 = r46;
                                                    } else {
                                                        r48 = Query;
                                                        arrayList4 = list6;
                                                    }
                                                    arrayList4.add(c8Var12);
                                                    r47 = r48;
                                                    if (!r47.moveToNext()) {
                                                        break;
                                                        break;
                                                    }
                                                    Query = r47;
                                                    r46 = r47;
                                                }
                                                r47.close();
                                                map8 = eVar7;
                                                r43 = r47;
                                            } else {
                                                ?? r413 = Query;
                                                map8 = Collections.EMPTY_MAP;
                                                r413.close();
                                                r43 = r413;
                                            }
                                            eVar6.put(strY, map8);
                                            list = r43;
                                        } else {
                                            list = list;
                                        }
                                        while (r19.hasNext()) {
                                            iIntValue2 = num6.intValue();
                                            if (this.f35399e.contains(num6)) {
                                                j1Var.c().F().f(num6, "Skipping failed audience ID");
                                            } else {
                                                it8 = ((List) map8.get(num6)).iterator();
                                                zA = true;
                                                while (true) {
                                                    if (!it8.hasNext()) {
                                                        map9 = map8;
                                                        gVar2 = gVar;
                                                        num3 = num6;
                                                        break;
                                                    }
                                                    c8 c8Var13 = (c8) it8.next();
                                                    gVar2 = gVar;
                                                    num3 = num6;
                                                    map9 = map8;
                                                    bVar2 = new b(this, this.f35398d, iIntValue2, c8Var13, 0);
                                                    Long l112 = this.C;
                                                    Long l113 = this.D;
                                                    iU = c8Var13.u();
                                                    h4Var = (h4) this.f35400f.get(num3);
                                                    if (h4Var == null) {
                                                        z12 = false;
                                                    } else {
                                                        z12 = h4Var.f35572d.get(iU);
                                                    }
                                                    zA = bVar2.a(l112, l113, o9VarA, j, rVarJ0, z12);
                                                    if (!zA) {
                                                        this.f35399e.add(num3);
                                                        break;
                                                    }
                                                    D(num3).a(bVar2);
                                                    num6 = num3;
                                                    map8 = map9;
                                                    gVar = gVar2;
                                                }
                                                if (!zA) {
                                                    this.f35399e.add(num3);
                                                }
                                                gVar = gVar2;
                                                map8 = map9;
                                            }
                                        }
                                    } else {
                                        continue;
                                    }
                                }
                            }
                        }
                        if (!z2) {
                            return new ArrayList();
                        }
                        if (!list2.isEmpty()) {
                            q.e eVar14 = new q.e();
                            it4 = list2.iterator();
                            uVar = eVar14;
                            while (it4.hasNext()) {
                                fa faVar5 = (fa) it4.next();
                                strV = faVar5.v();
                                map6 = (Map) uVar.get(strV);
                                if (map6 == null) {
                                    m mVarG15 = z3Var.g0();
                                    j1Var4 = (j1) mVarG15.f20791a;
                                    str9 = this.f35398d;
                                    mVarG15.y();
                                    mVarG15.x();
                                    w8.z.e(str9);
                                    w8.z.e(strV);
                                    eVar5 = new q.e();
                                    cursorQuery2 = mVarG15.q0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strV}, null, null, null);
                                    if (cursorQuery2.moveToFirst()) {
                                        it5 = it4;
                                        while (true) {
                                            i8 i8Var6 = (i8) ((h8) b4.k0(i8.B(), cursorQuery2.getBlob(1))).f();
                                            numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                                            list5 = (List) eVar5.get(numValueOf5);
                                            if (list5 == null) {
                                                j1Var5 = j1Var4;
                                                arrayList3 = new ArrayList();
                                                eVar5.put(numValueOf5, arrayList3);
                                            } else {
                                                j1Var5 = j1Var4;
                                                arrayList3 = list5;
                                            }
                                            arrayList3.add(i8Var6);
                                            str10 = str9;
                                            if (!cursorQuery2.moveToNext()) {
                                                break;
                                                break;
                                            }
                                            j1Var4 = j1Var5;
                                            str9 = str10;
                                        }
                                        cursorQuery2.close();
                                        map6 = eVar5;
                                    } else {
                                        it5 = it4;
                                        map6 = Collections.EMPTY_MAP;
                                        cursorQuery2.close();
                                    }
                                    uVar.put(strV, map6);
                                } else {
                                    it5 = it4;
                                }
                                it6 = map6.keySet().iterator();
                                uVar2 = uVar;
                                while (it6.hasNext()) {
                                    num2 = (Integer) it6.next();
                                    iIntValue = num2.intValue();
                                    if (this.f35399e.contains(num2)) {
                                        j1Var.c().F().f(num2, "Skipping failed audience ID");
                                        break;
                                        break;
                                    }
                                    it7 = ((List) map6.get(num2)).iterator();
                                    zB = true;
                                    uVar3 = uVar2;
                                    while (true) {
                                        if (it7.hasNext()) {
                                            i8Var = (i8) it7.next();
                                            map7 = map6;
                                            if (Log.isLoggable(j1Var.c().J(), 2)) {
                                                xs xsVarF7 = j1Var.c().F();
                                                if (i8Var.t()) {
                                                    numValueOf4 = Integer.valueOf(i8Var.u());
                                                } else {
                                                    numValueOf4 = null;
                                                }
                                                xsVarF7.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                                j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                                            }
                                            if (i8Var.t() || i8Var.u() > 256) {
                                                xs xsVarD7 = j1Var.c().D();
                                                s0 s0VarG7 = t0.G(this.f35398d);
                                                if (i8Var.t()) {
                                                    numValueOf3 = Integer.valueOf(i8Var.u());
                                                } else {
                                                    numValueOf3 = null;
                                                }
                                                xsVarD7.g("Invalid property filter ID. appId, id", s0VarG7, String.valueOf(numValueOf3));
                                                this.f35399e.add(num2);
                                                map6 = map7;
                                                uVar2 = uVar3;
                                                it6 = it6;
                                            } else {
                                                i10 = iIntValue;
                                                bVar = new b(this, this.f35398d, i10, i8Var, 1);
                                                Long l20 = this.C;
                                                Long l21 = this.D;
                                                int iU7 = i8Var.u();
                                                h4 h4Var6 = (h4) this.f35400f.get(num2);
                                                zB = bVar.b(l20, l21, faVar5, h4Var6 == null ? false : h4Var6.f35572d.get(iU7));
                                                if (zB) {
                                                    D(num2).a(bVar);
                                                    iIntValue = i10;
                                                    map6 = map7;
                                                    uVar3 = uVar3;
                                                    it6 = it6;
                                                } else {
                                                    this.f35399e.add(num2);
                                                    uVar3 = uVar3;
                                                }
                                            }
                                        } else {
                                            map7 = map6;
                                            uVar3 = uVar3;
                                            it6 = it6;
                                        }
                                        if (!zB) {
                                            this.f35399e.add(num2);
                                        }
                                        map6 = map7;
                                        uVar2 = uVar3;
                                        it6 = it6;
                                    }
                                }
                                it4 = it5;
                                uVar = uVar2;
                            }
                        }
                        arrayList2 = new ArrayList();
                        q.b<Integer> bVar7 = (q.b) this.f35400f.keySet();
                        bVar7.removeAll(this.f35399e);
                        while (r3.hasNext()) {
                            int iIntValue7 = num7.intValue();
                            h4 h4Var7 = (h4) this.f35400f.get(num7);
                            w8.z.h(h4Var7);
                            g9 g9VarB5 = h4Var7.b(iIntValue7);
                            arrayList2.add(g9VarB5);
                            mVarG1 = z3Var.g0();
                            j1Var3 = (j1) mVarG1.f20791a;
                            str8 = this.f35398d;
                            z9 z9VarV5 = g9VarB5.v();
                            mVarG1.y();
                            mVarG1.x();
                            w8.z.e(str8);
                            w8.z.h(z9VarV5);
                            byte[] bArrA5 = z9VarV5.a();
                            contentValues = new ContentValues();
                            contentValues.put("app_id", str8);
                            contentValues.put(str5, num7);
                            contentValues.put("current_results", bArrA5);
                            if (mVarG1.q0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                                j1Var3.c().B().f(t0.G(str8), "Failed to insert filter results (got -1). appId");
                            }
                        }
                        return arrayList2;
                    }
                    z10 = z8;
                    str2 = "data";
                    if (cursorQuery.moveToFirst()) {
                        Map map111 = Collections.EMPTY_MAP;
                        cursorQuery.close();
                        map2 = map111;
                        str3 = "Failed to merge filter. appId";
                        obj2 = "Database error querying filters. appId";
                        obj = obj;
                        r7 = r7;
                    } else {
                        eVar8 = new q.e();
                        r17 = obj;
                        r21 = r7;
                        while (true) {
                            i11 = cursorQuery.getInt(0);
                            z9 z9Var16 = (z9) ((y9) b4.k0(z9.B(), cursorQuery.getBlob(1))).f();
                            Object objValueOf3 = Integer.valueOf(i11);
                            eVar8.put(objValueOf3, z9Var16);
                            str3 = str14;
                            obj2 = objG;
                            obj3 = objValueOf3;
                            r14 = r21;
                            if (!cursorQuery.moveToNext()) {
                                break;
                                break;
                            }
                            str14 = str3;
                            objG = obj2;
                            r21 = r21;
                        }
                        cursorQuery.close();
                        obj = obj3;
                        r7 = r14;
                        map2 = eVar8;
                    }
                } catch (SQLiteException e35) {
                    e = e35;
                    r17 = obj;
                    r21 = r7;
                }
            } catch (Throwable th15) {
                th = th15;
                if (cursorQuery != null) {
                    cursorQuery.close();
                }
                throw th;
            }
            cursorQuery = mVarG13.q0().query("audience_filter_values", new String[]{"audience_id", "current_results"}, "app_id=?", new String[]{r7}, null, null, null);
        } catch (SQLiteException e36) {
            e = e36;
            r17 = obj;
            str3 = "Failed to merge filter. appId";
            obj2 = "Database error querying filters. appId";
            r21 = r7;
            cursorQuery = null;
        } catch (Throwable th16) {
            th = th16;
            cursorQuery = null;
            if (cursorQuery != null) {
                cursorQuery.close();
            }
            throw th;
        }
        map = map10;
        m mVarG16 = z3Var.g0();
        obj = (j1) mVarG16.f20791a;
        r7 = this.f35398d;
        mVarG16.y();
        mVarG16.x();
        w8.z.e(r7);
        if (map2.isEmpty()) {
            str5 = "audience_id";
            j1Var = j1Var6;
        } else {
            HashSet<Integer> hashSet5 = new HashSet(map2.keySet());
            if (z10) {
                String str116 = this.f35398d;
                mVarG0 = z3Var.g0();
                str6 = this.f35398d;
                mVarG0.y();
                mVarG0.x();
                w8.z.e(str6);
                eVar3 = new q.e();
                cursorRawQuery = mVarG0.q0().rawQuery("select audience_id, filter_id from event_filters where app_id = ? and session_scoped = 1 UNION select audience_id, filter_id from property_filters where app_id = ? and session_scoped = 1;", new String[]{str6, str6});
                if (cursorRawQuery.moveToFirst()) {
                    do {
                        numValueOf2 = Integer.valueOf(cursorRawQuery.getInt(0));
                        arrayList = (List) eVar3.get(numValueOf2);
                        if (arrayList == null) {
                            arrayList = new ArrayList();
                            eVar3.put(numValueOf2, arrayList);
                        }
                        arrayList.add(Integer.valueOf(cursorRawQuery.getInt(1)));
                    } while (cursorRawQuery.moveToNext());
                } else {
                    eVar3 = Collections.EMPTY_MAP;
                }
                cursorRawQuery.close();
                r11 = eVar3;
                w8.z.e(str116);
                eVar4 = new q.e();
                if (!map2.isEmpty()) {
                    it2 = map2.keySet().iterator();
                    while (it2.hasNext()) {
                        num = (Integer) it2.next();
                        num.getClass();
                        z9Var3 = (z9) map2.get(num);
                        list4 = (List) r11.get(num);
                        if (list4 != null) {
                        }
                        r18 = r11;
                        it3 = it2;
                        j1Var2 = j1Var6;
                        eVar4.put(num, z9Var3);
                        r11 = r18;
                        str15 = str15;
                        it2 = it3;
                        j1Var6 = j1Var2;
                    }
                }
                str4 = str15;
                j1Var = j1Var6;
                map3 = eVar4;
            } else {
                str4 = "audience_id";
                j1Var = j1Var6;
                map3 = map2;
            }
            map5 = map3;
            map4 = map2;
            while (r17.hasNext()) {
                num4.getClass();
                z9Var = (z9) map5.get(num4);
                bitSet = new BitSet();
                bitSet2 = new BitSet();
                eVar = new q.e();
                if (z9Var != null) {
                    while (r3.hasNext()) {
                        if (m9Var.t()) {
                            z9 z9Var17 = z9Var;
                            Integer numValueOf14 = Integer.valueOf(m9Var.u());
                            if (m9Var.v()) {
                                lValueOf = Long.valueOf(m9Var.w());
                            } else {
                                lValueOf = null;
                            }
                            eVar.put(numValueOf14, lValueOf);
                            z9Var = z9Var17;
                        }
                    }
                }
                z9Var2 = z9Var;
                eVar2 = new q.e();
                if (z9Var2 != null) {
                    it = z9Var2.z().iterator();
                    while (it.hasNext()) {
                        baVar = (ba) it.next();
                        if (!baVar.t()) {
                        }
                    }
                }
                Map map112 = map5;
                if (z9Var2 != null) {
                    i4 = 0;
                    while (i4 < z9Var2.u() * 64) {
                        if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.t(), i4)) {
                            z11 = zK;
                            j1Var.c().F().g("Filter already evaluated. audience ID, filter ID", num4, Integer.valueOf(i4));
                            bitSet2.set(i4);
                            if (b4.e0((com.google.android.gms.internal.measurement.o1) z9Var2.v(), i4)) {
                                bitSet.set(i4);
                            }
                            i4++;
                            zK = z11;
                        } else {
                            z11 = zK;
                        }
                        eVar.remove(Integer.valueOf(i4));
                        i4++;
                        zK = z11;
                    }
                }
                boolean z18 = zK;
                z9 z9Var18 = (z9) map4.get(num4);
                if (zK2) {
                    while (r2.hasNext()) {
                        int iU8 = c8Var2.u();
                        Integer num12 = num4;
                        jLongValue = this.D.longValue() / 1000;
                        if (c8Var2.C()) {
                            jLongValue = this.C.longValue() / 1000;
                        }
                        numValueOf = Integer.valueOf(iU8);
                        if (eVar.containsKey(numValueOf)) {
                            eVar.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        if (eVar2.containsKey(numValueOf)) {
                            eVar2.put(numValueOf, Long.valueOf(jLongValue));
                        }
                        num4 = num12;
                    }
                }
                this.f35400f.put(num4, new h4(this, this.f35398d, z9Var18, bitSet, bitSet2, eVar, eVar2));
                map = map;
                zK = z18;
                map4 = map4;
                zK2 = zK2;
                str3 = str3;
                map5 = map112;
            }
            str5 = str4;
        }
        str7 = str2;
        String str117 = str3;
        ?? r117 = obj2;
        if (!list.isEmpty()) {
            gVar = new rc.g(this);
            eVar6 = new q.e();
            while (r17.hasNext()) {
                o9VarA = gVar.a(o9Var, this.f35398d);
                if (o9VarA != null) {
                    rVarJ0 = z3Var.g0().j0(this.f35398d, o9Var, o9VarA.y());
                    z3Var.g0().a0("events", rVarJ0);
                    if (z2) {
                        j = rVarJ0.f35705c;
                        strY = o9VarA.y();
                        map8 = (Map) eVar6.get(strY);
                        if (map8 == null) {
                            m mVarG17 = z3Var.g0();
                            j1 j1Var14 = (j1) mVarG17.f20791a;
                            str11 = this.f35398d;
                            mVarG17.y();
                            mVarG17.x();
                            w8.z.e(str11);
                            w8.z.e(strY);
                            eVar7 = new q.e();
                            Query = mVarG17.q0().query("event_filters", new String[]{str5, str7}, "app_id=? AND event_name=?", new String[]{str11, strY}, null, null, null);
                            if (Query.moveToFirst()) {
                                str12 = str11;
                                Query = Query;
                                r46 = list;
                                while (true) {
                                    c8 c8Var14 = (c8) ((b8) b4.k0(c8.F(), Query.getBlob(1))).f();
                                    numValueOf6 = Integer.valueOf(Query.getInt(0));
                                    list6 = (List) eVar7.get(numValueOf6);
                                    if (list6 == null) {
                                        r46 = Query;
                                        arrayList4 = new ArrayList();
                                        eVar7.put(numValueOf6, arrayList4);
                                        r48 = r46;
                                    } else {
                                        r48 = Query;
                                        arrayList4 = list6;
                                    }
                                    arrayList4.add(c8Var14);
                                    r47 = r48;
                                    if (!r47.moveToNext()) {
                                        break;
                                        break;
                                    }
                                    Query = r47;
                                    r46 = r47;
                                }
                                r47.close();
                                map8 = eVar7;
                                r43 = r47;
                            } else {
                                ?? r414 = Query;
                                map8 = Collections.EMPTY_MAP;
                                r414.close();
                                r43 = r414;
                            }
                            eVar6.put(strY, map8);
                            list = r43;
                        } else {
                            list = list;
                        }
                        while (r19.hasNext()) {
                            iIntValue2 = num6.intValue();
                            if (this.f35399e.contains(num6)) {
                                j1Var.c().F().f(num6, "Skipping failed audience ID");
                            } else {
                                it8 = ((List) map8.get(num6)).iterator();
                                zA = true;
                                while (true) {
                                    if (!it8.hasNext()) {
                                        map9 = map8;
                                        gVar2 = gVar;
                                        num3 = num6;
                                        break;
                                    }
                                    c8 c8Var15 = (c8) it8.next();
                                    gVar2 = gVar;
                                    num3 = num6;
                                    map9 = map8;
                                    bVar2 = new b(this, this.f35398d, iIntValue2, c8Var15, 0);
                                    Long l114 = this.C;
                                    Long l115 = this.D;
                                    iU = c8Var15.u();
                                    h4Var = (h4) this.f35400f.get(num3);
                                    if (h4Var == null) {
                                        z12 = false;
                                    } else {
                                        z12 = h4Var.f35572d.get(iU);
                                    }
                                    zA = bVar2.a(l114, l115, o9VarA, j, rVarJ0, z12);
                                    if (!zA) {
                                        this.f35399e.add(num3);
                                        break;
                                    }
                                    D(num3).a(bVar2);
                                    num6 = num3;
                                    map8 = map9;
                                    gVar = gVar2;
                                }
                                if (!zA) {
                                    this.f35399e.add(num3);
                                }
                                gVar = gVar2;
                                map8 = map9;
                            }
                        }
                    } else {
                        continue;
                    }
                }
            }
        }
        if (!z2) {
            return new ArrayList();
        }
        if (!list2.isEmpty()) {
            q.e eVar15 = new q.e();
            it4 = list2.iterator();
            uVar = eVar15;
            while (it4.hasNext()) {
                fa faVar6 = (fa) it4.next();
                strV = faVar6.v();
                map6 = (Map) uVar.get(strV);
                if (map6 == null) {
                    m mVarG18 = z3Var.g0();
                    j1Var4 = (j1) mVarG18.f20791a;
                    str9 = this.f35398d;
                    mVarG18.y();
                    mVarG18.x();
                    w8.z.e(str9);
                    w8.z.e(strV);
                    eVar5 = new q.e();
                    cursorQuery2 = mVarG18.q0().query("property_filters", new String[]{str5, str7}, "app_id=? AND property_name=?", new String[]{str9, strV}, null, null, null);
                    if (cursorQuery2.moveToFirst()) {
                        it5 = it4;
                        while (true) {
                            i8 i8Var7 = (i8) ((h8) b4.k0(i8.B(), cursorQuery2.getBlob(1))).f();
                            numValueOf5 = Integer.valueOf(cursorQuery2.getInt(0));
                            list5 = (List) eVar5.get(numValueOf5);
                            if (list5 == null) {
                                j1Var5 = j1Var4;
                                arrayList3 = new ArrayList();
                                eVar5.put(numValueOf5, arrayList3);
                            } else {
                                j1Var5 = j1Var4;
                                arrayList3 = list5;
                            }
                            arrayList3.add(i8Var7);
                            str10 = str9;
                            if (!cursorQuery2.moveToNext()) {
                                break;
                                break;
                            }
                            j1Var4 = j1Var5;
                            str9 = str10;
                        }
                        cursorQuery2.close();
                        map6 = eVar5;
                    } else {
                        it5 = it4;
                        map6 = Collections.EMPTY_MAP;
                        cursorQuery2.close();
                    }
                    uVar.put(strV, map6);
                } else {
                    it5 = it4;
                }
                it6 = map6.keySet().iterator();
                uVar2 = uVar;
                while (it6.hasNext()) {
                    num2 = (Integer) it6.next();
                    iIntValue = num2.intValue();
                    if (this.f35399e.contains(num2)) {
                        j1Var.c().F().f(num2, "Skipping failed audience ID");
                        break;
                        break;
                    }
                    it7 = ((List) map6.get(num2)).iterator();
                    zB = true;
                    uVar3 = uVar2;
                    while (true) {
                        if (it7.hasNext()) {
                            i8Var = (i8) it7.next();
                            map7 = map6;
                            if (Log.isLoggable(j1Var.c().J(), 2)) {
                                xs xsVarF8 = j1Var.c().F();
                                if (i8Var.t()) {
                                    numValueOf4 = Integer.valueOf(i8Var.u());
                                } else {
                                    numValueOf4 = null;
                                }
                                xsVarF8.h("Evaluating filter. audience, filter, property", num2, numValueOf4, j1Var.m().c(i8Var.v()));
                                j1Var.c().F().f(z3Var.j0().b0(i8Var), "Filter definition");
                            }
                            if (i8Var.t()) {
                            }
                            xs xsVarD8 = j1Var.c().D();
                            s0 s0VarG8 = t0.G(this.f35398d);
                            if (i8Var.t()) {
                                numValueOf3 = Integer.valueOf(i8Var.u());
                            } else {
                                numValueOf3 = null;
                            }
                            xsVarD8.g("Invalid property filter ID. appId, id", s0VarG8, String.valueOf(numValueOf3));
                            this.f35399e.add(num2);
                            map6 = map7;
                            uVar2 = uVar3;
                            it6 = it6;
                        } else {
                            map7 = map6;
                            uVar3 = uVar3;
                            it6 = it6;
                        }
                        if (!zB) {
                            this.f35399e.add(num2);
                        }
                        map6 = map7;
                        uVar2 = uVar3;
                        it6 = it6;
                        D(num2).a(bVar);
                        iIntValue = i10;
                        map6 = map7;
                        uVar3 = uVar3;
                        it6 = it6;
                    }
                }
                it4 = it5;
                uVar = uVar2;
            }
        }
        arrayList2 = new ArrayList();
        q.b<Integer> bVar8 = (q.b) this.f35400f.keySet();
        bVar8.removeAll(this.f35399e);
        while (r3.hasNext()) {
            int iIntValue8 = num7.intValue();
            h4 h4Var8 = (h4) this.f35400f.get(num7);
            w8.z.h(h4Var8);
            g9 g9VarB6 = h4Var8.b(iIntValue8);
            arrayList2.add(g9VarB6);
            mVarG1 = z3Var.g0();
            j1Var3 = (j1) mVarG1.f20791a;
            str8 = this.f35398d;
            z9 z9VarV6 = g9VarB6.v();
            mVarG1.y();
            mVarG1.x();
            w8.z.e(str8);
            w8.z.h(z9VarV6);
            byte[] bArrA6 = z9VarV6.a();
            contentValues = new ContentValues();
            contentValues.put("app_id", str8);
            contentValues.put(str5, num7);
            contentValues.put("current_results", bArrA6);
            if (mVarG1.q0().insertWithOnConflict("audience_filter_values", null, contentValues, 5) == -1) {
                j1Var3.c().B().f(t0.G(str8), "Failed to insert filter results (got -1). appId");
            }
        }
        return arrayList2;
    }

    public final h4 D(Integer num) {
        if (this.f35400f.containsKey(num)) {
            return (h4) this.f35400f.get(num);
        }
        h4 h4Var = new h4(this, this.f35398d);
        this.f35400f.put(num, h4Var);
        return h4Var;
    }

    @Override // x9.u3
    public final void A() {
    }
}
