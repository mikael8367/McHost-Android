package t1;

import android.content.ClipDescription;
import android.os.Build;
import android.os.Bundle;
import android.view.View;
import android.view.accessibility.AccessibilityNodeInfo;
import android.view.accessibility.AccessibilityNodeProvider;
import cf.x5;
import com.fatfrog.mchost.R;
import com.unity3d.services.UnityAdsConstants;
import java.lang.reflect.Field;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends AccessibilityNodeProvider {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e0 f32734a;

    public x(e0 e0Var) {
        this.f32734a = e0Var;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final void addExtraDataToAccessibilityNodeInfo(int i4, AccessibilityNodeInfo accessibilityNodeInfo, String str, Bundle bundle) {
        this.f32734a.e(i4, accessibilityNodeInfo, str, bundle);
    }

    /* JADX WARN: Code duplicated, block: B:13:0x003a  */
    /* JADX WARN: Code duplicated, block: B:155:0x0300  */
    /* JADX WARN: Code duplicated, block: B:179:0x0365  */
    /* JADX WARN: Code duplicated, block: B:182:0x036c  */
    /* JADX WARN: Code duplicated, block: B:184:0x0376  */
    /* JADX WARN: Code duplicated, block: B:187:0x0389  */
    /* JADX WARN: Code duplicated, block: B:190:0x038e  */
    /* JADX WARN: Code duplicated, block: B:193:0x03a1  */
    /* JADX WARN: Code duplicated, block: B:195:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:198:0x03ac  */
    /* JADX WARN: Code duplicated, block: B:201:0x03c1  */
    /* JADX WARN: Code duplicated, block: B:204:0x03c6  */
    /* JADX WARN: Code duplicated, block: B:207:0x03dc  */
    /* JADX WARN: Code duplicated, block: B:210:0x03e1  */
    /* JADX WARN: Code duplicated, block: B:213:0x03f6  */
    /* JADX WARN: Code duplicated, block: B:220:0x040d  */
    /* JADX WARN: Code duplicated, block: B:221:0x0414  */
    /* JADX WARN: Code duplicated, block: B:223:0x0417  */
    /* JADX WARN: Code duplicated, block: B:230:0x0434  */
    /* JADX WARN: Code duplicated, block: B:232:0x0437  */
    /* JADX WARN: Code duplicated, block: B:234:0x044a  */
    /* JADX WARN: Code duplicated, block: B:237:0x0451  */
    /* JADX WARN: Code duplicated, block: B:238:0x0454  */
    /* JADX WARN: Code duplicated, block: B:241:0x0475  */
    /* JADX WARN: Code duplicated, block: B:248:0x0483  */
    /* JADX WARN: Code duplicated, block: B:254:0x0494  */
    /* JADX WARN: Code duplicated, block: B:256:0x049a  */
    /* JADX WARN: Code duplicated, block: B:260:0x04a4  */
    /* JADX WARN: Code duplicated, block: B:262:0x04aa  */
    /* JADX WARN: Code duplicated, block: B:264:0x04b0  */
    /* JADX WARN: Code duplicated, block: B:269:0x04c1  */
    /* JADX WARN: Code duplicated, block: B:272:0x04c5 A[LOOP:2: B:261:0x04a8->B:272:0x04c5, LOOP_END] */
    /* JADX WARN: Code duplicated, block: B:275:0x04cd  */
    /* JADX WARN: Code duplicated, block: B:277:0x04d3  */
    /* JADX WARN: Code duplicated, block: B:279:0x04db  */
    /* JADX WARN: Code duplicated, block: B:281:0x04e3  */
    /* JADX WARN: Code duplicated, block: B:283:0x04e6  */
    /* JADX WARN: Code duplicated, block: B:286:0x04eb  */
    /* JADX WARN: Code duplicated, block: B:293:0x050d  */
    /* JADX WARN: Code duplicated, block: B:300:0x0525  */
    /* JADX WARN: Code duplicated, block: B:303:0x0537  */
    /* JADX WARN: Code duplicated, block: B:306:0x053c  */
    /* JADX WARN: Code duplicated, block: B:308:0x054c  */
    /* JADX WARN: Code duplicated, block: B:309:0x0552  */
    /* JADX WARN: Code duplicated, block: B:312:0x055b  */
    /* JADX WARN: Code duplicated, block: B:319:0x0573  */
    /* JADX WARN: Code duplicated, block: B:320:0x0575  */
    /* JADX WARN: Code duplicated, block: B:323:0x057a  */
    /* JADX WARN: Code duplicated, block: B:326:0x0583  */
    /* JADX WARN: Code duplicated, block: B:329:0x0588  */
    /* JADX WARN: Code duplicated, block: B:332:0x059e  */
    /* JADX WARN: Code duplicated, block: B:335:0x05a3  */
    /* JADX WARN: Code duplicated, block: B:336:0x05b0  */
    /* JADX WARN: Code duplicated, block: B:338:0x05c3  */
    /* JADX WARN: Code duplicated, block: B:340:0x05c6  */
    /* JADX WARN: Code duplicated, block: B:342:0x05d3  */
    /* JADX WARN: Code duplicated, block: B:344:0x05e9  */
    /* JADX WARN: Code duplicated, block: B:348:0x05f7  */
    /* JADX WARN: Code duplicated, block: B:350:0x05fd  */
    /* JADX WARN: Code duplicated, block: B:351:0x05ff  */
    /* JADX WARN: Code duplicated, block: B:353:0x0605  */
    /* JADX WARN: Code duplicated, block: B:355:0x060b  */
    /* JADX WARN: Code duplicated, block: B:359:0x0622  */
    /* JADX WARN: Code duplicated, block: B:361:0x0625  */
    /* JADX WARN: Code duplicated, block: B:364:0x062d  */
    /* JADX WARN: Code duplicated, block: B:366:0x063b  */
    /* JADX WARN: Code duplicated, block: B:368:0x063e  */
    /* JADX WARN: Code duplicated, block: B:370:0x064c  */
    /* JADX WARN: Code duplicated, block: B:378:0x065b  */
    /* JADX WARN: Code duplicated, block: B:381:0x066b  */
    /* JADX WARN: Code duplicated, block: B:383:0x067e  */
    /* JADX WARN: Code duplicated, block: B:385:0x0696  */
    /* JADX WARN: Code duplicated, block: B:387:0x06a5  */
    /* JADX WARN: Code duplicated, block: B:391:0x06b4  */
    /* JADX WARN: Code duplicated, block: B:393:0x06ba  */
    /* JADX WARN: Code duplicated, block: B:394:0x06bd  */
    /* JADX WARN: Code duplicated, block: B:396:0x06c1  */
    /* JADX WARN: Code duplicated, block: B:397:0x06c4  */
    /* JADX WARN: Code duplicated, block: B:400:0x06d4  */
    /* JADX WARN: Code duplicated, block: B:404:0x06f1  */
    /* JADX WARN: Code duplicated, block: B:407:0x06fc  */
    /* JADX WARN: Code duplicated, block: B:413:0x0712  */
    /* JADX WARN: Code duplicated, block: B:415:0x0715  */
    /* JADX WARN: Code duplicated, block: B:417:0x0723  */
    /* JADX WARN: Code duplicated, block: B:420:0x0727  */
    /* JADX WARN: Code duplicated, block: B:421:0x0729  */
    /* JADX WARN: Code duplicated, block: B:423:0x072c  */
    /* JADX WARN: Code duplicated, block: B:426:0x0741  */
    /* JADX WARN: Code duplicated, block: B:429:0x074b  */
    /* JADX WARN: Code duplicated, block: B:431:0x0753  */
    /* JADX WARN: Code duplicated, block: B:433:0x075c  */
    /* JADX WARN: Code duplicated, block: B:434:0x075e  */
    /* JADX WARN: Code duplicated, block: B:436:0x0761  */
    /* JADX WARN: Code duplicated, block: B:437:0x0764  */
    /* JADX WARN: Code duplicated, block: B:441:0x076f  */
    /* JADX WARN: Code duplicated, block: B:443:0x0778  */
    /* JADX WARN: Code duplicated, block: B:444:0x077a  */
    /* JADX WARN: Code duplicated, block: B:446:0x077d  */
    /* JADX WARN: Code duplicated, block: B:447:0x0780  */
    /* JADX WARN: Code duplicated, block: B:451:0x078d  */
    /* JADX WARN: Code duplicated, block: B:465:0x07b9  */
    /* JADX WARN: Code duplicated, block: B:479:0x07fc  */
    /* JADX WARN: Code duplicated, block: B:482:0x0803  */
    /* JADX WARN: Code duplicated, block: B:485:0x080e  */
    /* JADX WARN: Code duplicated, block: B:488:0x0815  */
    /* JADX WARN: Code duplicated, block: B:489:0x0819  */
    /* JADX WARN: Code duplicated, block: B:492:0x0828  */
    /* JADX WARN: Code duplicated, block: B:494:0x0830  */
    /* JADX WARN: Code duplicated, block: B:497:0x0835  */
    /* JADX WARN: Code duplicated, block: B:500:0x084a  */
    /* JADX WARN: Code duplicated, block: B:503:0x084f  */
    /* JADX WARN: Code duplicated, block: B:506:0x0864  */
    /* JADX WARN: Code duplicated, block: B:509:0x0869  */
    /* JADX WARN: Code duplicated, block: B:512:0x087e  */
    /* JADX WARN: Code duplicated, block: B:514:0x088e  */
    /* JADX WARN: Code duplicated, block: B:516:0x089d  */
    /* JADX WARN: Code duplicated, block: B:520:0x08ab  */
    /* JADX WARN: Code duplicated, block: B:522:0x08ae  */
    /* JADX WARN: Code duplicated, block: B:524:0x08c3  */
    /* JADX WARN: Code duplicated, block: B:527:0x08ca  */
    /* JADX WARN: Code duplicated, block: B:529:0x08d1  */
    /* JADX WARN: Code duplicated, block: B:531:0x08dd  */
    /* JADX WARN: Code duplicated, block: B:533:0x08e3  */
    /* JADX WARN: Code duplicated, block: B:535:0x08ec  */
    /* JADX WARN: Code duplicated, block: B:537:0x08f0  */
    /* JADX WARN: Code duplicated, block: B:539:0x08f6  */
    /* JADX WARN: Code duplicated, block: B:542:0x0905  */
    /* JADX WARN: Code duplicated, block: B:544:0x0913  */
    /* JADX WARN: Code duplicated, block: B:548:0x0923  */
    /* JADX WARN: Code duplicated, block: B:549:0x0927  */
    /* JADX WARN: Code duplicated, block: B:551:0x092d  */
    /* JADX WARN: Code duplicated, block: B:554:0x0948  */
    /* JADX WARN: Code duplicated, block: B:556:0x0956  */
    /* JADX WARN: Code duplicated, block: B:557:0x095c  */
    /* JADX WARN: Code duplicated, block: B:559:0x096c  */
    /* JADX WARN: Code duplicated, block: B:571:0x099e  */
    /* JADX WARN: Code duplicated, block: B:581:0x04ca A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:582:0x04cb A[EDGE_INSN: B:582:0x04cb->B:274:0x04cb BREAK  A[LOOP:2: B:261:0x04a8->B:272:0x04c5], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:585:0x06a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:586:0x06a7 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:589:0x05ec A[SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r11v35, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference failed for: r3v85, types: [kg.a, kotlin.jvm.internal.n] */
    /* JADX WARN: Type inference fix 'apply assigned field type' failed
    java.lang.UnsupportedOperationException: ArgType.getObject(), call class: class jadx.core.dex.instructions.args.ArgType$PrimitiveArg
    	at jadx.core.dex.instructions.args.ArgType.getObject(ArgType.java:596)
    	at jadx.core.dex.attributes.nodes.ClassTypeVarsAttr.getTypeVarsMapFor(ClassTypeVarsAttr.java:35)
    	at jadx.core.dex.nodes.utils.TypeUtils.replaceClassGenerics(TypeUtils.java:177)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.insertExplicitUseCast(FixTypesVisitor.java:397)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.tryFieldTypeWithNewCasts(FixTypesVisitor.java:359)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.applyFieldType(FixTypesVisitor.java:309)
    	at jadx.core.dex.visitors.typeinference.FixTypesVisitor.visit(FixTypesVisitor.java:94)
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo createAccessibilityNodeInfo(int i4) {
        AccessibilityNodeInfo accessibilityNodeInfo;
        boolean z2;
        s sVar;
        Object obj;
        y1.a aVar;
        Object obj2;
        y1.a aVar2;
        String strS;
        boolean z8;
        ArrayList arrayList;
        CharSequence charSequenceE;
        boolean z10;
        Object obj3;
        y1.f fVar;
        Object obj4;
        y1.b bVar;
        ArrayList arrayList2;
        Object obj5;
        boolean zA;
        int size;
        int size2;
        List listG;
        int size3;
        int i10;
        y1.n nVar;
        Object obj6;
        y1.n nVarI;
        Object obj7;
        y1.h hVar;
        Object obj8;
        Object obj9;
        y1.h hVar2;
        boolean z11;
        int i11;
        Object obj10;
        CharSequence charSequence;
        boolean zV;
        Bundle extras;
        Integer num;
        s sVar2;
        Integer num2;
        p2.h hVarY;
        p2.h hVarY2;
        Object obj11;
        y1.a aVar3;
        Object obj12;
        y1.a aVar4;
        Object obj13;
        y1.a aVar5;
        y1.t tVar;
        List list;
        int size4;
        int[] iArr;
        Map map;
        ArrayList arrayListV;
        ArrayList arrayList3;
        boolean z12;
        Object obj14;
        boolean z13;
        boolean zA2;
        m2.l lVar;
        boolean z14;
        f3.b bVar2;
        boolean z15;
        f3.b bVar3;
        Object obj15;
        Object obj16;
        Object obj17;
        y1.b bVar4;
        ArrayList arrayList4;
        List listG2;
        int size5;
        int i12;
        int i13;
        boolean zA3;
        int i14;
        int i15;
        Object obj18;
        Object obj19;
        y1.n nVar2;
        float f10;
        float f11;
        float f12;
        y1.t tVar2;
        float f13;
        Object obj20;
        y1.a aVar6;
        String str;
        Object obj21;
        List list2;
        boolean z16;
        androidx.compose.ui.node.a aVarR;
        y1.j jVarN;
        boolean zA4;
        Object obj22;
        y1.j jVarN2;
        boolean z17;
        boolean z18;
        Object obj23;
        Object obj24;
        y1.a aVar7;
        Object obj25;
        y1.a aVar8;
        Object obj26;
        y1.a aVar9;
        Object obj27;
        y1.a aVar10;
        ClipDescription primaryClipDescription;
        boolean zHasMimeType;
        boolean zBooleanValue;
        androidx.lifecycle.p lifecycle;
        e0 e0Var = this.f32734a;
        s sVar3 = e0Var.f32556d;
        m viewTreeOwners = sVar3.getViewTreeOwners();
        if (((viewTreeOwners == null || (lifecycle = viewTreeOwners.f32606a.getLifecycle()) == null) ? null : lifecycle.b()) == androidx.lifecycle.o.f1478a) {
            accessibilityNodeInfo = null;
        } else {
            AccessibilityNodeInfo accessibilityNodeInfoObtain = AccessibilityNodeInfo.obtain();
            f3.c cVar = new f3.c(accessibilityNodeInfoObtain);
            z1 z1Var = (z1) e0Var.o().get(Integer.valueOf(i4));
            if (z1Var == null) {
                accessibilityNodeInfo = null;
            } else {
                y1.n nVar3 = z1Var.f32758a;
                if (i4 == -1) {
                    Field field = e3.e0.f20544a;
                    Object parentForAccessibility = sVar3.getParentForAccessibility();
                    View view = parentForAccessibility instanceof View ? (View) parentForAccessibility : null;
                    cVar.f21587b = -1;
                    accessibilityNodeInfoObtain.setParent(view);
                } else {
                    y1.n nVarI2 = nVar3.i();
                    Integer numValueOf = nVarI2 != null ? Integer.valueOf(nVarI2.f36432g) : null;
                    if (numValueOf == null) {
                        throw new IllegalStateException(s.f0.n("semanticsNode ", i4, " has null parent").toString());
                    }
                    int iIntValue = numValueOf.intValue();
                    if (iIntValue == sVar3.getSemanticsOwner().a().f36432g) {
                        iIntValue = -1;
                    }
                    cVar.f21587b = iIntValue;
                    accessibilityNodeInfoObtain.setParent(sVar3, iIntValue);
                }
                cVar.f21588c = i4;
                accessibilityNodeInfoObtain.setSource(sVar3, i4);
                accessibilityNodeInfoObtain.setBoundsInScreen(e0Var.f(z1Var));
                q.v vVar = e0Var.O;
                cVar.f("android.view.View");
                y1.j jVar = nVar3.f36429d;
                y1.j jVar2 = nVar3.f36429d;
                LinkedHashMap linkedHashMap = jVar.f36422a;
                androidx.compose.ui.node.a aVar11 = nVar3.f36428c;
                Object obj28 = linkedHashMap.get(y1.q.f36457s);
                if (obj28 == null) {
                    obj28 = null;
                }
                y1.g gVar = (y1.g) obj28;
                if (gVar != null) {
                    int i16 = gVar.f36394a;
                    if (nVar3.f36430e || nVar3.g(false, true).isEmpty()) {
                        if (i16 == 4) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", sVar3.getContext().getResources().getString(R.string.tab));
                        } else if (i16 == 2) {
                            accessibilityNodeInfoObtain.getExtras().putCharSequence("AccessibilityNodeInfo.roleDescription", sVar3.getContext().getResources().getString(R.string.switch_role));
                        } else {
                            String strM = f0.m(i16);
                            if (i16 != 5 || nVar3.k() || jVar.f36423b) {
                                cVar.f(strM);
                            }
                        }
                    }
                }
                if (linkedHashMap.containsKey(y1.i.f36405h)) {
                    cVar.f("android.widget.EditText");
                }
                if (nVar3.h().f36422a.containsKey(y1.q.f36459u)) {
                    cVar.f("android.widget.TextView");
                }
                accessibilityNodeInfoObtain.setPackageName(sVar3.getContext().getPackageName());
                accessibilityNodeInfoObtain.setImportantForAccessibility(f0.u(nVar3));
                List listG3 = nVar3.g(false, true);
                int size6 = listG3.size();
                int i17 = 0;
                while (i17 < size6) {
                    y1.n nVar4 = (y1.n) listG3.get(i17);
                    int i18 = size6;
                    List list3 = listG3;
                    if (e0Var.o().containsKey(Integer.valueOf(nVar4.f36432g))) {
                        p2.h hVar3 = sVar3.getAndroidViewsHandler$ui_release().getLayoutNodeToHolder().get(nVar4.f36428c);
                        if (hVar3 != null) {
                            accessibilityNodeInfoObtain.addChild(hVar3);
                        } else {
                            int i19 = nVar4.f36432g;
                            if (i19 != -1) {
                                accessibilityNodeInfoObtain.addChild(sVar3, i19);
                            }
                        }
                    }
                    i17++;
                    size6 = i18;
                    listG3 = list3;
                }
                int i20 = e0Var.I;
                accessibilityNodeInfo = cVar.f21586a;
                if (i4 == i20) {
                    accessibilityNodeInfo.setAccessibilityFocused(true);
                    cVar.a(f3.b.f21578d);
                } else {
                    accessibilityNodeInfo.setAccessibilityFocused(false);
                    cVar.a(f3.b.f21577c);
                }
                accessibilityNodeInfoObtain.setText(e0Var.r(nVar3));
                y1.t tVar3 = y1.q.D;
                if (linkedHashMap.containsKey(tVar3)) {
                    accessibilityNodeInfoObtain.setContentInvalid(true);
                    Object obj29 = linkedHashMap.get(tVar3);
                    if (obj29 == null) {
                        obj29 = null;
                    }
                    accessibilityNodeInfoObtain.setError((CharSequence) obj29);
                }
                String strQ = e0Var.q(nVar3);
                if (Build.VERSION.SDK_INT >= 30) {
                    a3.a.h(accessibilityNodeInfo, strQ);
                } else {
                    accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.STATE_DESCRIPTION_KEY", strQ);
                }
                accessibilityNodeInfoObtain.setCheckable(e0.p(nVar3));
                Object obj30 = linkedHashMap.get(y1.q.B);
                if (obj30 == null) {
                    obj30 = null;
                }
                z1.a aVar12 = (z1.a) obj30;
                if (aVar12 != null) {
                    if (aVar12 == z1.a.f36889a) {
                        accessibilityNodeInfo.setChecked(true);
                    } else if (aVar12 == z1.a.f36890b) {
                        accessibilityNodeInfo.setChecked(false);
                    }
                }
                Object obj31 = linkedHashMap.get(y1.q.A);
                if (obj31 == null) {
                    obj31 = null;
                }
                Boolean bool = (Boolean) obj31;
                if (bool != null) {
                    boolean zBooleanValue2 = bool.booleanValue();
                    if (gVar != null && gVar.f36394a == 4) {
                        accessibilityNodeInfoObtain.setSelected(zBooleanValue2);
                    } else {
                        accessibilityNodeInfo.setChecked(zBooleanValue2);
                    }
                }
                if (!jVar.f36423b || nVar3.g(false, true).isEmpty()) {
                    List list4 = (List) x5.i(jVar2, y1.q.f36440a);
                    accessibilityNodeInfoObtain.setContentDescription(list4 != null ? (String) wf.m.m0(list4) : null);
                }
                Object obj32 = linkedHashMap.get(y1.q.f36458t);
                if (obj32 == null) {
                    obj32 = null;
                }
                String str2 = (String) obj32;
                if (str2 != null) {
                    y1.n nVarI3 = nVar3;
                    while (true) {
                        if (nVarI3 == null) {
                            zBooleanValue = false;
                            break;
                        }
                        y1.j jVar3 = nVarI3.f36429d;
                        y1.t tVar4 = y1.r.f36465a;
                        y1.n nVar5 = nVarI3;
                        if (jVar3.f36422a.containsKey(tVar4)) {
                            zBooleanValue = ((Boolean) jVar3.a(tVar4)).booleanValue();
                            break;
                        }
                        nVarI3 = nVar5.i();
                    }
                    if (zBooleanValue) {
                        accessibilityNodeInfoObtain.setViewIdResourceName(str2);
                    }
                }
                Object obj33 = linkedHashMap.get(y1.q.f36447h);
                if (obj33 == null) {
                    obj33 = null;
                }
                if (((vf.r) obj33) != null) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        accessibilityNodeInfo.setHeading(true);
                    } else {
                        Bundle extras2 = accessibilityNodeInfo.getExtras();
                        if (extras2 != null) {
                            extras2.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (extras2.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-3)) | 2);
                        }
                    }
                }
                accessibilityNodeInfoObtain.setPassword(nVar3.h().f36422a.containsKey(y1.q.C));
                y1.t tVar5 = y1.i.f36405h;
                accessibilityNodeInfoObtain.setEditable(linkedHashMap.containsKey(tVar5));
                accessibilityNodeInfoObtain.setEnabled(f0.f(nVar3));
                y1.t tVar6 = y1.q.f36449k;
                accessibilityNodeInfoObtain.setFocusable(linkedHashMap.containsKey(tVar6));
                if (accessibilityNodeInfoObtain.isFocusable()) {
                    accessibilityNodeInfoObtain.setFocused(((Boolean) jVar.a(tVar6)).booleanValue());
                    if (accessibilityNodeInfoObtain.isFocused()) {
                        accessibilityNodeInfo.addAction(2);
                    } else {
                        accessibilityNodeInfo.addAction(1);
                    }
                }
                s1.w0 w0VarC = nVar3.c();
                if (w0VarC != null ? w0VarC.K0() : false) {
                    z2 = false;
                } else if (jVar2.f36422a.containsKey(y1.q.f36451m)) {
                    z2 = false;
                } else {
                    z2 = true;
                }
                accessibilityNodeInfo.setVisibleToUser(z2);
                Object obj34 = linkedHashMap.get(y1.q.j);
                if (obj34 == null) {
                    obj34 = null;
                }
                if (((y1.e) obj34) != null) {
                    accessibilityNodeInfoObtain.setLiveRegion(1);
                }
                accessibilityNodeInfo.setClickable(false);
                Object obj35 = linkedHashMap.get(y1.i.f36399b);
                if (obj35 == null) {
                    obj35 = null;
                }
                y1.a aVar13 = (y1.a) obj35;
                if (aVar13 != null) {
                    Object obj36 = linkedHashMap.get(y1.q.A);
                    if (obj36 == null) {
                        obj36 = null;
                    }
                    sVar = sVar3;
                    boolean zA5 = kotlin.jvm.internal.m.a(obj36, Boolean.TRUE);
                    accessibilityNodeInfo.setClickable(!zA5);
                    if (f0.f(nVar3) && !zA5) {
                        cVar.a(new f3.b(null, 16, aVar13.f36387a, null));
                    }
                    accessibilityNodeInfo.setLongClickable(false);
                    obj = linkedHashMap.get(y1.i.f36400c);
                    if (obj == null) {
                        obj = null;
                    }
                    aVar = (y1.a) obj;
                    if (aVar != null) {
                        accessibilityNodeInfo.setLongClickable(true);
                        if (f0.f(nVar3)) {
                            cVar.a(new f3.b(null, 32, aVar.f36387a, null));
                        }
                    }
                    obj2 = linkedHashMap.get(y1.i.f36410n);
                    if (obj2 == null) {
                        obj2 = null;
                    }
                    aVar2 = (y1.a) obj2;
                    if (aVar2 != null) {
                        cVar.a(new f3.b(null, 16384, aVar2.f36387a, null));
                    }
                    if (f0.f(nVar3)) {
                        obj24 = linkedHashMap.get(tVar5);
                        if (obj24 == null) {
                            obj24 = null;
                        }
                        aVar7 = (y1.a) obj24;
                        if (aVar7 != null) {
                            cVar.a(new f3.b(null, 2097152, aVar7.f36387a, null));
                        }
                        obj25 = linkedHashMap.get(y1.i.f36409m);
                        if (obj25 == null) {
                            obj25 = null;
                        }
                        aVar8 = (y1.a) obj25;
                        if (aVar8 != null) {
                            cVar.a(new f3.b(null, android.R.id.accessibilityActionImeEnter, aVar8.f36387a, null));
                        }
                        obj26 = linkedHashMap.get(y1.i.f36411o);
                        if (obj26 == null) {
                            obj26 = null;
                        }
                        aVar9 = (y1.a) obj26;
                        if (aVar9 != null) {
                            cVar.a(new f3.b(null, 65536, aVar9.f36387a, null));
                        }
                        obj27 = linkedHashMap.get(y1.i.f36412p);
                        if (obj27 == null) {
                            obj27 = null;
                        }
                        aVar10 = (y1.a) obj27;
                        if (aVar10 != null && accessibilityNodeInfoObtain.isFocused()) {
                            primaryClipDescription = sVar.m348getClipboardManager().f32582a.getPrimaryClipDescription();
                            if (primaryClipDescription != null) {
                                zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                            } else {
                                zHasMimeType = false;
                            }
                            if (zHasMimeType) {
                                cVar.a(new f3.b(null, 32768, aVar10.f36387a, null));
                            }
                        }
                    }
                    strS = e0.s(nVar3);
                    if (strS != null || strS.length() == 0) {
                        z8 = true;
                    } else {
                        z8 = false;
                    }
                    if (!z8) {
                        accessibilityNodeInfoObtain.setTextSelection(e0Var.n(nVar3), e0Var.m(nVar3));
                        obj20 = linkedHashMap.get(y1.i.f36404g);
                        if (obj20 == null) {
                            obj20 = null;
                        }
                        aVar6 = (y1.a) obj20;
                        if (aVar6 != null) {
                            str = aVar6.f36387a;
                        } else {
                            str = null;
                        }
                        cVar.a(new f3.b(null, 131072, str, null));
                        accessibilityNodeInfo.addAction(256);
                        accessibilityNodeInfo.addAction(512);
                        accessibilityNodeInfo.setMovementGranularities(11);
                        obj21 = linkedHashMap.get(y1.q.f36440a);
                        if (obj21 == null) {
                            obj21 = null;
                        }
                        list2 = (List) obj21;
                        if (list2 != null || list2.isEmpty()) {
                            z16 = true;
                        } else {
                            z16 = false;
                        }
                        if (z16 && linkedHashMap.containsKey(y1.i.f36398a)) {
                            if (linkedHashMap.containsKey(tVar5)) {
                                obj23 = linkedHashMap.get(tVar6);
                                if (obj23 == null) {
                                    obj23 = null;
                                }
                                if (!kotlin.jvm.internal.m.a(obj23, Boolean.TRUE)) {
                                    aVarR = aVar11.r();
                                    while (true) {
                                        if (aVarR == null) {
                                            aVarR = null;
                                            break;
                                        }
                                        jVarN2 = aVarR.n();
                                        if (jVarN2 != null) {
                                            z17 = false;
                                        } else {
                                            z17 = false;
                                        }
                                        if (z17) {
                                            break;
                                            break;
                                        }
                                        aVarR = aVarR.r();
                                    }
                                    if (aVarR != null) {
                                        jVarN = aVarR.n();
                                        if (jVarN != null) {
                                            obj22 = jVarN.f36422a.get(tVar6);
                                            if (obj22 == null) {
                                                obj22 = null;
                                            }
                                            zA4 = kotlin.jvm.internal.m.a(obj22, Boolean.TRUE);
                                        } else {
                                            zA4 = false;
                                        }
                                        if (zA4) {
                                        }
                                    }
                                }
                            } else {
                                aVarR = aVar11.r();
                                while (true) {
                                    if (aVarR == null) {
                                        aVarR = null;
                                        break;
                                    }
                                    jVarN2 = aVarR.n();
                                    if (jVarN2 != null || !jVarN2.f36423b) {
                                        z17 = false;
                                    } else if (jVarN2.f36422a.containsKey(y1.i.f36405h)) {
                                        z17 = true;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        break;
                                    }
                                    aVarR = aVarR.r();
                                }
                                if (aVarR != null) {
                                    jVarN = aVarR.n();
                                    if (jVarN != null) {
                                        obj22 = jVarN.f36422a.get(tVar6);
                                        if (obj22 == null) {
                                            obj22 = null;
                                        }
                                        zA4 = kotlin.jvm.internal.m.a(obj22, Boolean.TRUE);
                                    } else {
                                        zA4 = false;
                                    }
                                    z18 = zA4 ? false : true;
                                }
                            }
                            if (!z18) {
                                accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                            }
                        }
                    }
                    arrayList = new ArrayList();
                    arrayList.add("androidx.compose.ui.semantics.id");
                    charSequenceE = cVar.e();
                    if (charSequenceE != null || charSequenceE.length() == 0) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (!z10 && linkedHashMap.containsKey(y1.i.f36398a)) {
                        arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                    }
                    if (linkedHashMap.containsKey(y1.q.f36458t)) {
                        arrayList.add("androidx.compose.ui.semantics.testTag");
                    }
                    f.f32566a.a(accessibilityNodeInfoObtain, arrayList);
                    obj3 = linkedHashMap.get(y1.q.f36442c);
                    if (obj3 == null) {
                        obj3 = null;
                    }
                    fVar = (y1.f) obj3;
                    if (fVar != null) {
                        f10 = fVar.f36392a;
                        pg.d dVar = fVar.f36393b;
                        f11 = dVar.f29945a;
                        f12 = dVar.f29946b;
                        tVar2 = y1.i.f36403f;
                        if (linkedHashMap.containsKey(tVar2)) {
                            cVar.f("android.widget.SeekBar");
                        } else {
                            cVar.f("android.widget.ProgressBar");
                        }
                        if (fVar != y1.f.f36391c) {
                            accessibilityNodeInfoObtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, f11, f12, f10));
                        }
                        if (linkedHashMap.containsKey(tVar2) && f0.f(nVar3)) {
                            if (f12 < f11) {
                                f13 = f11;
                            } else {
                                f13 = f12;
                            }
                            if (f10 < f13) {
                                cVar.a(f3.b.f21579e);
                            }
                            if (f11 > f12) {
                                f11 = f12;
                            }
                            if (f10 > f11) {
                                cVar.a(f3.b.f21580f);
                            }
                        }
                    }
                    v.a(cVar, nVar3);
                    obj4 = nVar3.h().f36422a.get(y1.q.f36445f);
                    if (obj4 == null) {
                        obj4 = null;
                    }
                    bVar = (y1.b) obj4;
                    if (bVar != null) {
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(bVar.f36389a, bVar.f36390b, false, 0));
                    } else {
                        arrayList2 = new ArrayList();
                        obj5 = nVar3.h().f36422a.get(y1.q.f36444e);
                        if (obj5 == null) {
                            obj5 = null;
                        }
                        if (obj5 != null) {
                            listG = nVar3.g(false, true);
                            size3 = listG.size();
                            i10 = 0;
                            while (i10 < size3) {
                                nVar = (y1.n) listG.get(i10);
                                List list5 = listG;
                                if (nVar.h().f36422a.containsKey(y1.q.A)) {
                                    arrayList2.add(nVar);
                                }
                                i10++;
                                listG = list5;
                            }
                        }
                        if (!arrayList2.isEmpty()) {
                            zA = z7.e0.a(arrayList2);
                            if (zA) {
                                size = 1;
                            } else {
                                size = arrayList2.size();
                            }
                            if (zA) {
                                size2 = arrayList2.size();
                            } else {
                                size2 = 1;
                            }
                            accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, size2, false, 0));
                        }
                    }
                    obj6 = nVar3.h().f36422a.get(y1.q.f36446g);
                    if (obj6 == null) {
                        obj6 = null;
                    }
                    if (obj6 == null) {
                        throw new ClassCastException();
                    }
                    nVarI = nVar3.i();
                    if (nVarI != null) {
                        obj16 = nVarI.h().f36422a.get(y1.q.f36444e);
                        if (obj16 == null) {
                            obj16 = null;
                        }
                        if (obj16 != null) {
                            obj17 = nVarI.h().f36422a.get(y1.q.f36445f);
                            if (obj17 == null) {
                                obj17 = null;
                            }
                            bVar4 = (y1.b) obj17;
                            if (bVar4 != null || (bVar4.f36389a >= 0 && bVar4.f36390b >= 0)) {
                                if (nVar3.h().f36422a.containsKey(y1.q.A)) {
                                    arrayList4 = new ArrayList();
                                    listG2 = nVarI.g(false, true);
                                    size5 = listG2.size();
                                    i12 = 0;
                                    i13 = 0;
                                    while (i12 < size5) {
                                        nVar2 = (y1.n) listG2.get(i12);
                                        List list6 = listG2;
                                        int i21 = size5;
                                        if (nVar2.h().f36422a.containsKey(y1.q.A)) {
                                            arrayList4.add(nVar2);
                                            if (nVar2.f36428c.s() < aVar11.s()) {
                                                i13++;
                                            }
                                        }
                                        i12++;
                                        listG2 = list6;
                                        size5 = i21;
                                    }
                                    if (!arrayList4.isEmpty()) {
                                        zA3 = z7.e0.a(arrayList4);
                                        if (zA3) {
                                            i14 = 0;
                                        } else {
                                            i14 = i13;
                                        }
                                        if (zA3) {
                                            i15 = i13;
                                        } else {
                                            i15 = 0;
                                        }
                                        obj18 = nVar3.h().f36422a.get(y1.q.A);
                                        obj19 = obj18;
                                        if (obj18 == null) {
                                            obj19 = Boolean.FALSE;
                                        }
                                        accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) obj19).booleanValue()));
                                    }
                                }
                            }
                        }
                    }
                    obj7 = linkedHashMap.get(y1.q.f36453o);
                    if (obj7 == null) {
                        obj7 = null;
                    }
                    hVar = (y1.h) obj7;
                    obj8 = linkedHashMap.get(y1.i.f36401d);
                    if (obj8 == null) {
                        obj8 = null;
                    }
                    y1.a aVar14 = (y1.a) obj8;
                    if (hVar != null && aVar14 != null) {
                        obj14 = nVar3.h().f36422a.get(y1.q.f36445f);
                        if (obj14 == null) {
                            obj14 = null;
                        }
                        if (obj14 == null) {
                            obj15 = nVar3.h().f36422a.get(y1.q.f36444e);
                            if (obj15 == null) {
                                obj15 = null;
                            }
                            if (obj15 != null) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                        } else {
                            z13 = true;
                        }
                        if (!z13) {
                            cVar.f("android.widget.HorizontalScrollView");
                        }
                        if (((Number) hVar.f36396b.invoke()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            accessibilityNodeInfo.setScrollable(true);
                        }
                        if (f0.f(nVar3)) {
                            zA2 = e0.A(hVar);
                            lVar = m2.l.f28119b;
                            if (zA2) {
                                cVar.a(f3.b.f21579e);
                                if (aVar11.O == lVar) {
                                    z15 = true;
                                } else {
                                    z15 = false;
                                }
                                if (z15) {
                                    bVar3 = f3.b.f21582h;
                                } else {
                                    bVar3 = f3.b.j;
                                }
                                cVar.a(bVar3);
                            }
                            if (e0.z(hVar)) {
                                cVar.a(f3.b.f21580f);
                                if (aVar11.O == lVar) {
                                    z14 = true;
                                } else {
                                    z14 = false;
                                }
                                if (z14) {
                                    bVar2 = f3.b.j;
                                } else {
                                    bVar2 = f3.b.f21582h;
                                }
                                cVar.a(bVar2);
                            }
                        }
                    }
                    obj9 = linkedHashMap.get(y1.q.f36454p);
                    if (obj9 == null) {
                        obj9 = null;
                    }
                    hVar2 = (y1.h) obj9;
                    if (hVar2 != null || aVar14 == null) {
                        z11 = true;
                    } else {
                        Object obj37 = nVar3.h().f36422a.get(y1.q.f36445f);
                        if (obj37 == null) {
                            obj37 = null;
                        }
                        if (obj37 == null) {
                            Object obj38 = nVar3.h().f36422a.get(y1.q.f36444e);
                            if (obj38 == null) {
                                obj38 = null;
                            }
                            if (obj38 != null) {
                                z12 = true;
                            } else {
                                z12 = false;
                            }
                        } else {
                            z12 = true;
                        }
                        if (!z12) {
                            cVar.f("android.widget.ScrollView");
                        }
                        z11 = true;
                        if (((Number) hVar2.f36396b.invoke()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                            accessibilityNodeInfo.setScrollable(true);
                        }
                        if (f0.f(nVar3)) {
                            if (e0.A(hVar2)) {
                                cVar.a(f3.b.f21579e);
                                cVar.a(f3.b.f21583i);
                            }
                            if (e0.z(hVar2)) {
                                cVar.a(f3.b.f21580f);
                                cVar.a(f3.b.f21581g);
                            }
                        }
                    }
                    i11 = Build.VERSION.SDK_INT;
                    if (i11 >= 29) {
                        w.a(cVar, nVar3);
                    }
                    obj10 = linkedHashMap.get(y1.q.f36443d);
                    if (obj10 == null) {
                        obj10 = null;
                    }
                    charSequence = (CharSequence) obj10;
                    if (i11 >= 28) {
                        accessibilityNodeInfo.setPaneTitle(charSequence);
                    } else {
                        accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                    }
                    if (f0.f(nVar3)) {
                        obj11 = linkedHashMap.get(y1.i.f36413q);
                        if (obj11 == null) {
                            obj11 = null;
                        }
                        aVar3 = (y1.a) obj11;
                        if (aVar3 != null) {
                            cVar.a(new f3.b(null, 262144, aVar3.f36387a, null));
                        }
                        obj12 = linkedHashMap.get(y1.i.f36414r);
                        if (obj12 == null) {
                            obj12 = null;
                        }
                        aVar4 = (y1.a) obj12;
                        if (aVar4 != null) {
                            cVar.a(new f3.b(null, 524288, aVar4.f36387a, null));
                        }
                        obj13 = linkedHashMap.get(y1.i.f36415s);
                        if (obj13 == null) {
                            obj13 = null;
                        }
                        aVar5 = (y1.a) obj13;
                        if (aVar5 != null) {
                            cVar.a(new f3.b(null, 1048576, aVar5.f36387a, null));
                        }
                        tVar = y1.i.f36417u;
                        if (linkedHashMap.containsKey(tVar)) {
                            list = (List) jVar.a(tVar);
                            size4 = list.size();
                            iArr = e0.f32552m0;
                            if (size4 < 32) {
                                throw new IllegalStateException("Can't have more than 32 custom actions for one widget");
                            }
                            q.v vVar2 = new q.v(0);
                            LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                            if (vVar.f30120a) {
                                q.k.a(vVar);
                            }
                            if (r.a.a(vVar.f30123d, i4, vVar.f30121b) < 0) {
                                z11 = false;
                            }
                            if (z11) {
                                map = (Map) vVar.d(i4);
                                arrayListV = wf.l.V(iArr);
                                arrayList3 = new ArrayList();
                                if (list.size() <= 0) {
                                    if (list.get(0) == null) {
                                        throw new ClassCastException();
                                    }
                                    kotlin.jvm.internal.m.c(map);
                                    throw null;
                                }
                                if (arrayList3.size() > 0) {
                                    if (arrayList3.get(0) == null) {
                                        throw new ClassCastException();
                                    }
                                    ((Number) arrayListV.get(0)).intValue();
                                    throw null;
                                }
                            } else if (list.size() > 0) {
                                list.get(0).getClass();
                                throw new ClassCastException();
                            }
                            e0Var.N.f(i4, vVar2);
                            vVar.f(i4, linkedHashMap2);
                        }
                    }
                    zV = e0Var.v(nVar3);
                    if (i11 >= 28) {
                        accessibilityNodeInfo.setScreenReaderFocusable(zV);
                    } else {
                        extras = accessibilityNodeInfo.getExtras();
                        if (extras != null) {
                            extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zV ? 1 : 0) | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                        }
                    }
                    num = (Integer) e0Var.f32553a0.get(Integer.valueOf(i4));
                    if (num != null) {
                        hVarY2 = f0.y(sVar.getAndroidViewsHandler$ui_release(), num.intValue());
                        if (hVarY2 != null) {
                            accessibilityNodeInfo.setTraversalBefore(hVarY2);
                            sVar2 = sVar;
                        } else {
                            sVar2 = sVar;
                            accessibilityNodeInfo.setTraversalBefore(sVar2, num.intValue());
                        }
                        e0Var.e(i4, accessibilityNodeInfoObtain, e0Var.f32555c0, null);
                    } else {
                        sVar2 = sVar;
                    }
                    num2 = (Integer) e0Var.f32554b0.get(Integer.valueOf(i4));
                    if (num2 != null && (hVarY = f0.y(sVar2.getAndroidViewsHandler$ui_release(), num2.intValue())) != null) {
                        accessibilityNodeInfo.setTraversalAfter(hVarY);
                        e0Var.e(i4, accessibilityNodeInfoObtain, e0Var.f32557d0, null);
                    }
                } else {
                    sVar = sVar3;
                }
                accessibilityNodeInfo.setLongClickable(false);
                obj = linkedHashMap.get(y1.i.f36400c);
                if (obj == null) {
                    obj = null;
                }
                aVar = (y1.a) obj;
                if (aVar != null) {
                    accessibilityNodeInfo.setLongClickable(true);
                    if (f0.f(nVar3)) {
                        cVar.a(new f3.b(null, 32, aVar.f36387a, null));
                    }
                }
                obj2 = linkedHashMap.get(y1.i.f36410n);
                if (obj2 == null) {
                    obj2 = null;
                }
                aVar2 = (y1.a) obj2;
                if (aVar2 != null) {
                    cVar.a(new f3.b(null, 16384, aVar2.f36387a, null));
                }
                if (f0.f(nVar3)) {
                    obj24 = linkedHashMap.get(tVar5);
                    if (obj24 == null) {
                        obj24 = null;
                    }
                    aVar7 = (y1.a) obj24;
                    if (aVar7 != null) {
                        cVar.a(new f3.b(null, 2097152, aVar7.f36387a, null));
                    }
                    obj25 = linkedHashMap.get(y1.i.f36409m);
                    if (obj25 == null) {
                        obj25 = null;
                    }
                    aVar8 = (y1.a) obj25;
                    if (aVar8 != null) {
                        cVar.a(new f3.b(null, android.R.id.accessibilityActionImeEnter, aVar8.f36387a, null));
                    }
                    obj26 = linkedHashMap.get(y1.i.f36411o);
                    if (obj26 == null) {
                        obj26 = null;
                    }
                    aVar9 = (y1.a) obj26;
                    if (aVar9 != null) {
                        cVar.a(new f3.b(null, 65536, aVar9.f36387a, null));
                    }
                    obj27 = linkedHashMap.get(y1.i.f36412p);
                    if (obj27 == null) {
                        obj27 = null;
                    }
                    aVar10 = (y1.a) obj27;
                    if (aVar10 != null) {
                        primaryClipDescription = sVar.m348getClipboardManager().f32582a.getPrimaryClipDescription();
                        if (primaryClipDescription != null) {
                            zHasMimeType = primaryClipDescription.hasMimeType("text/*");
                        } else {
                            zHasMimeType = false;
                        }
                        if (zHasMimeType) {
                            cVar.a(new f3.b(null, 32768, aVar10.f36387a, null));
                        }
                    }
                }
                strS = e0.s(nVar3);
                if (strS != null) {
                    z8 = true;
                } else {
                    z8 = true;
                }
                if (!z8) {
                    accessibilityNodeInfoObtain.setTextSelection(e0Var.n(nVar3), e0Var.m(nVar3));
                    obj20 = linkedHashMap.get(y1.i.f36404g);
                    if (obj20 == null) {
                        obj20 = null;
                    }
                    aVar6 = (y1.a) obj20;
                    if (aVar6 != null) {
                        str = aVar6.f36387a;
                    } else {
                        str = null;
                    }
                    cVar.a(new f3.b(null, 131072, str, null));
                    accessibilityNodeInfo.addAction(256);
                    accessibilityNodeInfo.addAction(512);
                    accessibilityNodeInfo.setMovementGranularities(11);
                    obj21 = linkedHashMap.get(y1.q.f36440a);
                    if (obj21 == null) {
                        obj21 = null;
                    }
                    list2 = (List) obj21;
                    if (list2 != null) {
                        z16 = true;
                    } else {
                        z16 = true;
                    }
                    if (z16) {
                        if (linkedHashMap.containsKey(tVar5)) {
                            aVarR = aVar11.r();
                            while (true) {
                                if (aVarR == null) {
                                    aVarR = null;
                                    break;
                                }
                                jVarN2 = aVarR.n();
                                if (jVarN2 != null) {
                                    z17 = false;
                                } else {
                                    z17 = false;
                                }
                                if (z17) {
                                    break;
                                    break;
                                }
                                aVarR = aVarR.r();
                            }
                            if (aVarR != null) {
                                jVarN = aVarR.n();
                                if (jVarN != null) {
                                    obj22 = jVarN.f36422a.get(tVar6);
                                    if (obj22 == null) {
                                        obj22 = null;
                                    }
                                    zA4 = kotlin.jvm.internal.m.a(obj22, Boolean.TRUE);
                                } else {
                                    zA4 = false;
                                }
                                if (zA4) {
                                }
                            }
                        } else {
                            obj23 = linkedHashMap.get(tVar6);
                            if (obj23 == null) {
                                obj23 = null;
                            }
                            if (!kotlin.jvm.internal.m.a(obj23, Boolean.TRUE)) {
                                aVarR = aVar11.r();
                                while (true) {
                                    if (aVarR == null) {
                                        aVarR = null;
                                        break;
                                    }
                                    jVarN2 = aVarR.n();
                                    if (jVarN2 != null) {
                                        z17 = false;
                                    } else {
                                        z17 = false;
                                    }
                                    if (z17) {
                                        break;
                                        break;
                                    }
                                    aVarR = aVarR.r();
                                }
                                if (aVarR != null) {
                                    jVarN = aVarR.n();
                                    if (jVarN != null) {
                                        obj22 = jVarN.f36422a.get(tVar6);
                                        if (obj22 == null) {
                                            obj22 = null;
                                        }
                                        zA4 = kotlin.jvm.internal.m.a(obj22, Boolean.TRUE);
                                    } else {
                                        zA4 = false;
                                    }
                                    if (zA4) {
                                    }
                                }
                            }
                        }
                        if (!z18) {
                            accessibilityNodeInfo.setMovementGranularities(accessibilityNodeInfoObtain.getMovementGranularities() | 20);
                        }
                    }
                }
                arrayList = new ArrayList();
                arrayList.add("androidx.compose.ui.semantics.id");
                charSequenceE = cVar.e();
                if (charSequenceE != null) {
                    z10 = true;
                } else {
                    z10 = true;
                }
                if (!z10) {
                    arrayList.add("android.view.accessibility.extra.DATA_TEXT_CHARACTER_LOCATION_KEY");
                }
                if (linkedHashMap.containsKey(y1.q.f36458t)) {
                    arrayList.add("androidx.compose.ui.semantics.testTag");
                }
                f.f32566a.a(accessibilityNodeInfoObtain, arrayList);
                obj3 = linkedHashMap.get(y1.q.f36442c);
                if (obj3 == null) {
                    obj3 = null;
                }
                fVar = (y1.f) obj3;
                if (fVar != null) {
                    f10 = fVar.f36392a;
                    pg.d dVar2 = fVar.f36393b;
                    f11 = dVar2.f29945a;
                    f12 = dVar2.f29946b;
                    tVar2 = y1.i.f36403f;
                    if (linkedHashMap.containsKey(tVar2)) {
                        cVar.f("android.widget.SeekBar");
                    } else {
                        cVar.f("android.widget.ProgressBar");
                    }
                    if (fVar != y1.f.f36391c) {
                        accessibilityNodeInfoObtain.setRangeInfo(AccessibilityNodeInfo.RangeInfo.obtain(1, f11, f12, f10));
                    }
                    if (linkedHashMap.containsKey(tVar2)) {
                        if (f12 < f11) {
                            f13 = f11;
                        } else {
                            f13 = f12;
                        }
                        if (f10 < f13) {
                            cVar.a(f3.b.f21579e);
                        }
                        if (f11 > f12) {
                            f11 = f12;
                        }
                        if (f10 > f11) {
                            cVar.a(f3.b.f21580f);
                        }
                    }
                }
                v.a(cVar, nVar3);
                obj4 = nVar3.h().f36422a.get(y1.q.f36445f);
                if (obj4 == null) {
                    obj4 = null;
                }
                bVar = (y1.b) obj4;
                if (bVar != null) {
                    accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(bVar.f36389a, bVar.f36390b, false, 0));
                } else {
                    arrayList2 = new ArrayList();
                    obj5 = nVar3.h().f36422a.get(y1.q.f36444e);
                    if (obj5 == null) {
                        obj5 = null;
                    }
                    if (obj5 != null) {
                        listG = nVar3.g(false, true);
                        size3 = listG.size();
                        i10 = 0;
                        while (i10 < size3) {
                            nVar = (y1.n) listG.get(i10);
                            List list7 = listG;
                            if (nVar.h().f36422a.containsKey(y1.q.A)) {
                                arrayList2.add(nVar);
                            }
                            i10++;
                            listG = list7;
                        }
                    }
                    if (!arrayList2.isEmpty()) {
                        zA = z7.e0.a(arrayList2);
                        if (zA) {
                            size = 1;
                        } else {
                            size = arrayList2.size();
                        }
                        if (zA) {
                            size2 = arrayList2.size();
                        } else {
                            size2 = 1;
                        }
                        accessibilityNodeInfo.setCollectionInfo(AccessibilityNodeInfo.CollectionInfo.obtain(size, size2, false, 0));
                    }
                }
                obj6 = nVar3.h().f36422a.get(y1.q.f36446g);
                if (obj6 == null) {
                    obj6 = null;
                }
                if (obj6 == null) {
                    throw new ClassCastException();
                }
                nVarI = nVar3.i();
                if (nVarI != null) {
                    obj16 = nVarI.h().f36422a.get(y1.q.f36444e);
                    if (obj16 == null) {
                        obj16 = null;
                    }
                    if (obj16 != null) {
                        obj17 = nVarI.h().f36422a.get(y1.q.f36445f);
                        if (obj17 == null) {
                            obj17 = null;
                        }
                        bVar4 = (y1.b) obj17;
                        if (bVar4 != null) {
                            if (nVar3.h().f36422a.containsKey(y1.q.A)) {
                                arrayList4 = new ArrayList();
                                listG2 = nVarI.g(false, true);
                                size5 = listG2.size();
                                i12 = 0;
                                i13 = 0;
                                while (i12 < size5) {
                                    nVar2 = (y1.n) listG2.get(i12);
                                    List list8 = listG2;
                                    int i22 = size5;
                                    if (nVar2.h().f36422a.containsKey(y1.q.A)) {
                                        arrayList4.add(nVar2);
                                        if (nVar2.f36428c.s() < aVar11.s()) {
                                            i13++;
                                        }
                                    }
                                    i12++;
                                    listG2 = list8;
                                    size5 = i22;
                                }
                                if (!arrayList4.isEmpty()) {
                                    zA3 = z7.e0.a(arrayList4);
                                    if (zA3) {
                                        i14 = 0;
                                    } else {
                                        i14 = i13;
                                    }
                                    if (zA3) {
                                        i15 = i13;
                                    } else {
                                        i15 = 0;
                                    }
                                    obj18 = nVar3.h().f36422a.get(y1.q.A);
                                    obj19 = obj18;
                                    if (obj18 == null) {
                                        obj19 = Boolean.FALSE;
                                    }
                                    accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) obj19).booleanValue()));
                                }
                            }
                        } else {
                            if (nVar3.h().f36422a.containsKey(y1.q.A)) {
                                arrayList4 = new ArrayList();
                                listG2 = nVarI.g(false, true);
                                size5 = listG2.size();
                                i12 = 0;
                                i13 = 0;
                                while (i12 < size5) {
                                    nVar2 = (y1.n) listG2.get(i12);
                                    List list9 = listG2;
                                    int i23 = size5;
                                    if (nVar2.h().f36422a.containsKey(y1.q.A)) {
                                        arrayList4.add(nVar2);
                                        if (nVar2.f36428c.s() < aVar11.s()) {
                                            i13++;
                                        }
                                    }
                                    i12++;
                                    listG2 = list9;
                                    size5 = i23;
                                }
                                if (!arrayList4.isEmpty()) {
                                    zA3 = z7.e0.a(arrayList4);
                                    if (zA3) {
                                        i14 = 0;
                                    } else {
                                        i14 = i13;
                                    }
                                    if (zA3) {
                                        i15 = i13;
                                    } else {
                                        i15 = 0;
                                    }
                                    obj18 = nVar3.h().f36422a.get(y1.q.A);
                                    obj19 = obj18;
                                    if (obj18 == null) {
                                        obj19 = Boolean.FALSE;
                                    }
                                    accessibilityNodeInfo.setCollectionItemInfo(AccessibilityNodeInfo.CollectionItemInfo.obtain(i14, 1, i15, 1, false, ((Boolean) obj19).booleanValue()));
                                }
                            }
                        }
                    }
                }
                obj7 = linkedHashMap.get(y1.q.f36453o);
                if (obj7 == null) {
                    obj7 = null;
                }
                hVar = (y1.h) obj7;
                obj8 = linkedHashMap.get(y1.i.f36401d);
                if (obj8 == null) {
                    obj8 = null;
                }
                y1.a aVar15 = (y1.a) obj8;
                if (hVar != null) {
                    obj14 = nVar3.h().f36422a.get(y1.q.f36445f);
                    if (obj14 == null) {
                        obj14 = null;
                    }
                    if (obj14 == null) {
                        obj15 = nVar3.h().f36422a.get(y1.q.f36444e);
                        if (obj15 == null) {
                            obj15 = null;
                        }
                        if (obj15 != null) {
                            z13 = true;
                        } else {
                            z13 = false;
                        }
                    } else {
                        z13 = true;
                    }
                    if (!z13) {
                        cVar.f("android.widget.HorizontalScrollView");
                    }
                    if (((Number) hVar.f36396b.invoke()).floatValue() > UnityAdsConstants.SafeGuards.InitRequestRetryPolicy.MIN_JITTER_PCT) {
                        accessibilityNodeInfo.setScrollable(true);
                    }
                    if (f0.f(nVar3)) {
                        zA2 = e0.A(hVar);
                        lVar = m2.l.f28119b;
                        if (zA2) {
                            cVar.a(f3.b.f21579e);
                            if (aVar11.O == lVar) {
                                z15 = true;
                            } else {
                                z15 = false;
                            }
                            if (z15) {
                                bVar3 = f3.b.j;
                            } else {
                                bVar3 = f3.b.f21582h;
                            }
                            cVar.a(bVar3);
                        }
                        if (e0.z(hVar)) {
                            cVar.a(f3.b.f21580f);
                            if (aVar11.O == lVar) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                bVar2 = f3.b.f21582h;
                            } else {
                                bVar2 = f3.b.j;
                            }
                            cVar.a(bVar2);
                        }
                    }
                }
                obj9 = linkedHashMap.get(y1.q.f36454p);
                if (obj9 == null) {
                    obj9 = null;
                }
                hVar2 = (y1.h) obj9;
                if (hVar2 != null) {
                    z11 = true;
                } else {
                    z11 = true;
                }
                i11 = Build.VERSION.SDK_INT;
                if (i11 >= 29) {
                    w.a(cVar, nVar3);
                }
                obj10 = linkedHashMap.get(y1.q.f36443d);
                if (obj10 == null) {
                    obj10 = null;
                }
                charSequence = (CharSequence) obj10;
                if (i11 >= 28) {
                    accessibilityNodeInfo.setPaneTitle(charSequence);
                } else {
                    accessibilityNodeInfo.getExtras().putCharSequence("androidx.view.accessibility.AccessibilityNodeInfoCompat.PANE_TITLE_KEY", charSequence);
                }
                if (f0.f(nVar3)) {
                    obj11 = linkedHashMap.get(y1.i.f36413q);
                    if (obj11 == null) {
                        obj11 = null;
                    }
                    aVar3 = (y1.a) obj11;
                    if (aVar3 != null) {
                        cVar.a(new f3.b(null, 262144, aVar3.f36387a, null));
                    }
                    obj12 = linkedHashMap.get(y1.i.f36414r);
                    if (obj12 == null) {
                        obj12 = null;
                    }
                    aVar4 = (y1.a) obj12;
                    if (aVar4 != null) {
                        cVar.a(new f3.b(null, 524288, aVar4.f36387a, null));
                    }
                    obj13 = linkedHashMap.get(y1.i.f36415s);
                    if (obj13 == null) {
                        obj13 = null;
                    }
                    aVar5 = (y1.a) obj13;
                    if (aVar5 != null) {
                        cVar.a(new f3.b(null, 1048576, aVar5.f36387a, null));
                    }
                    tVar = y1.i.f36417u;
                    if (linkedHashMap.containsKey(tVar)) {
                        list = (List) jVar.a(tVar);
                        size4 = list.size();
                        iArr = e0.f32552m0;
                        if (size4 < 32) {
                            throw new IllegalStateException("Can't have more than 32 custom actions for one widget");
                        }
                        q.v vVar3 = new q.v(0);
                        LinkedHashMap linkedHashMap3 = new LinkedHashMap();
                        if (vVar.f30120a) {
                            q.k.a(vVar);
                        }
                        if (r.a.a(vVar.f30123d, i4, vVar.f30121b) < 0) {
                            z11 = false;
                        }
                        if (z11) {
                            map = (Map) vVar.d(i4);
                            arrayListV = wf.l.V(iArr);
                            arrayList3 = new ArrayList();
                            if (list.size() <= 0) {
                                if (list.get(0) == null) {
                                    throw new ClassCastException();
                                }
                                kotlin.jvm.internal.m.c(map);
                                throw null;
                            }
                            if (arrayList3.size() > 0) {
                                if (arrayList3.get(0) == null) {
                                    throw new ClassCastException();
                                }
                                ((Number) arrayListV.get(0)).intValue();
                                throw null;
                            }
                        } else if (list.size() > 0) {
                            list.get(0).getClass();
                            throw new ClassCastException();
                        }
                        e0Var.N.f(i4, vVar3);
                        vVar.f(i4, linkedHashMap3);
                    }
                }
                zV = e0Var.v(nVar3);
                if (i11 >= 28) {
                    accessibilityNodeInfo.setScreenReaderFocusable(zV);
                } else {
                    extras = accessibilityNodeInfo.getExtras();
                    if (extras != null) {
                        extras.putInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", (zV ? 1 : 0) | (extras.getInt("androidx.view.accessibility.AccessibilityNodeInfoCompat.BOOLEAN_PROPERTY_KEY", 0) & (-2)));
                    }
                }
                num = (Integer) e0Var.f32553a0.get(Integer.valueOf(i4));
                if (num != null) {
                    hVarY2 = f0.y(sVar.getAndroidViewsHandler$ui_release(), num.intValue());
                    if (hVarY2 != null) {
                        accessibilityNodeInfo.setTraversalBefore(hVarY2);
                        sVar2 = sVar;
                    } else {
                        sVar2 = sVar;
                        accessibilityNodeInfo.setTraversalBefore(sVar2, num.intValue());
                    }
                    e0Var.e(i4, accessibilityNodeInfoObtain, e0Var.f32555c0, null);
                } else {
                    sVar2 = sVar;
                }
                num2 = (Integer) e0Var.f32554b0.get(Integer.valueOf(i4));
                if (num2 != null) {
                    accessibilityNodeInfo.setTraversalAfter(hVarY);
                    e0Var.e(i4, accessibilityNodeInfoObtain, e0Var.f32557d0, null);
                }
            }
        }
        if (e0Var.K && i4 == e0Var.I) {
            e0Var.J = accessibilityNodeInfo;
        }
        return accessibilityNodeInfo;
    }

    @Override // android.view.accessibility.AccessibilityNodeProvider
    public final AccessibilityNodeInfo findFocus(int i4) {
        return createAccessibilityNodeInfo(this.f32734a.I);
    }

    /* JADX WARN: Can't fix incorrect switch cases order, some code will duplicate */
    /* JADX WARN: Code duplicated, block: B:139:0x01e6  */
    /* JADX WARN: Code duplicated, block: B:245:0x035f  */
    /* JADX WARN: Code duplicated, block: B:247:0x0363  */
    /* JADX WARN: Code duplicated, block: B:248:0x0365  */
    /* JADX WARN: Code duplicated, block: B:251:0x036a  */
    /* JADX WARN: Code duplicated, block: B:252:0x036c  */
    /* JADX WARN: Code duplicated, block: B:255:0x0372  */
    /* JADX WARN: Code duplicated, block: B:256:0x0374  */
    /* JADX WARN: Code duplicated, block: B:259:0x037a  */
    /* JADX WARN: Code duplicated, block: B:260:0x037c  */
    /* JADX WARN: Code duplicated, block: B:263:0x0382  */
    /* JADX WARN: Code duplicated, block: B:264:0x0384  */
    /* JADX WARN: Code duplicated, block: B:267:0x038a  */
    /* JADX WARN: Code duplicated, block: B:268:0x038c  */
    /* JADX WARN: Code duplicated, block: B:275:0x0398  */
    /* JADX WARN: Code duplicated, block: B:284:0x03a7  */
    /* JADX WARN: Code duplicated, block: B:286:0x03af  */
    /* JADX WARN: Code duplicated, block: B:289:0x03ba  */
    /* JADX WARN: Code duplicated, block: B:292:0x03bf  */
    /* JADX WARN: Code duplicated, block: B:294:0x03c3  */
    /* JADX WARN: Code duplicated, block: B:296:0x03cb  */
    /* JADX WARN: Code duplicated, block: B:297:0x03cd  */
    /* JADX WARN: Code duplicated, block: B:301:0x03d3  */
    /* JADX WARN: Code duplicated, block: B:304:0x03db  */
    /* JADX WARN: Code duplicated, block: B:307:0x03e2  */
    /* JADX WARN: Code duplicated, block: B:309:0x03f4  */
    /* JADX WARN: Code duplicated, block: B:311:0x0412  */
    /* JADX WARN: Code duplicated, block: B:315:0x0419  */
    /* JADX WARN: Code duplicated, block: B:317:0x0423  */
    /* JADX WARN: Code duplicated, block: B:320:0x0428 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:339:0x045a  */
    /* JADX WARN: Code duplicated, block: B:341:0x0462  */
    /* JADX WARN: Code duplicated, block: B:342:0x0464  */
    /* JADX WARN: Code duplicated, block: B:345:0x0469 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:348:0x0471 A[ADDED_TO_REGION] */
    /* JADX WARN: Code duplicated, block: B:349:0x0473  */
    /* JADX WARN: Code duplicated, block: B:352:0x0478  */
    /* JADX WARN: Code duplicated, block: B:355:0x047f  */
    /* JADX WARN: Code duplicated, block: B:450:0x05b1  */
    /* JADX WARN: Code duplicated, block: B:455:0x05cc  */
    /* JADX WARN: Code duplicated, block: B:462:0x05de  */
    /* JADX WARN: Code duplicated, block: B:464:0x05e2  */
    /* JADX WARN: Code duplicated, block: B:466:0x05f6  */
    /* JADX WARN: Code duplicated, block: B:468:0x05fa  */
    /* JADX WARN: Code restructure failed: missing block: B:535:0x0187, code lost:
    
        r1 = null;
     */
    @Override // android.view.accessibility.AccessibilityNodeProvider
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct add '--show-bad-code' argument
    */
    public final boolean performAction(int r21, int r22, android.os.Bundle r23) {
        /*
            Method dump skipped, instruction units count: 1902
            To view this dump add '--comments-level debug' option
        */
        throw new UnsupportedOperationException("Method not decompiled: t1.x.performAction(int, int, android.os.Bundle):boolean");
    }
}
