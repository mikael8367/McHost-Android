package cf;

import java.io.File;
import java.util.ArrayList;
import org.json.JSONObject;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class b6 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final ArrayList f3283a = wf.m.A0(th.E(af.f3242a), th.F(xe.f5290a, bc.f3303a, se.f4853a, b5.f3281a, re.f4775a, ye.f5361a, ve.f5100a, ue.f5021a, qe.f4705a, te.f4940a));

    public static r7 a(String id2) throws sc {
        kotlin.jvm.internal.m.f(id2, "id");
        ArrayList arrayList = f3283a;
        int size = arrayList.size();
        Object obj = null;
        boolean z2 = false;
        Object obj2 = null;
        int i4 = 0;
        while (true) {
            if (i4 >= size) {
                if (!z2) {
                    break;
                }
                obj = obj2;
                break;
            }
            Object obj3 = arrayList.get(i4);
            i4++;
            if (((r7) obj3).getId().equals(id2)) {
                if (z2) {
                    break;
                }
                z2 = true;
                obj2 = obj3;
            }
        }
        r7 r7Var = (r7) obj;
        if (r7Var != null) {
            return r7Var;
        }
        throw new sc("LOADER_UNSUPPORTED", "No adapter supports this launch format.", wf.u.f35061a);
    }

    public static pi b(File root, String json) {
        kotlin.jvm.internal.m.f(root, "root");
        kotlin.jvm.internal.m.f(json, "json");
        String string = new JSONObject(json).getString("adapter");
        kotlin.jvm.internal.m.c(string);
        pi piVarC = a(string).c(root);
        boolean zA = kotlin.jvm.internal.m.a(new JSONObject(piVarC.e()).toString(), new JSONObject(json).toString());
        wf.u uVar = wf.u.f35061a;
        if (!zA) {
            throw new sc("CONFLICTING_METADATA", "Installed launch profile changed.", uVar);
        }
        if (piVarC.f4631l != q7.f4675d || d.f(piVarC.f4621a, piVarC.f4622b)) {
            return piVarC;
        }
        throw new sc("LOADER_UNSUPPORTED", "This Quilt generation is not available in this build.", uVar);
    }
}
