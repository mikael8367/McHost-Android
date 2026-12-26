package cf;

import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class ik {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final sg.i f4006a = new sg.i("[0-9]+(\\.[0-9]+){1,2}");

    public static boolean a(String server, ArrayList arrayList) {
        kotlin.jvm.internal.m.f(server, "server");
        sg.i iVar = f4006a;
        if (!iVar.e(server)) {
            return true;
        }
        ArrayList arrayList2 = new ArrayList();
        int size = arrayList.size();
        int i4 = 0;
        while (i4 < size) {
            Object obj = arrayList.get(i4);
            i4++;
            if (iVar.e((String) obj)) {
                arrayList2.add(obj);
            }
        }
        String str = (String) wf.m.x0(arrayList2, new j6(new androidx.room.i0(2, gi.f3821b, ei.class, "compareMinecraft", "compareMinecraft$app_release(Ljava/lang/String;Ljava/lang/String;)I", 0, 5), 4));
        return str == null || ei.a(server, str) < 0;
    }
}
