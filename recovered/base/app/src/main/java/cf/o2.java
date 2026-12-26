package cf;

import com.unity3d.ads.core.data.datasource.AndroidStaticDeviceInfoDataSource;
import java.io.File;
import java.util.ArrayList;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class o2 extends cg.i implements kg.e {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f4482a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ File f4483b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public /* synthetic */ o2(File file, ag.c cVar, int i4) {
        super(2, cVar);
        this.f4482a = i4;
        this.f4483b = file;
    }

    @Override // cg.a
    public final ag.c create(Object obj, ag.c cVar) {
        switch (this.f4482a) {
            case 0:
                return new o2(this.f4483b, cVar, 0);
            case 1:
                return new o2(this.f4483b, cVar, 1);
            case 2:
                return new o2(this.f4483b, cVar, 2);
            default:
                return new o2(this.f4483b, cVar, 3);
        }
    }

    @Override // kg.e
    public final Object invoke(Object obj, Object obj2) {
        ug.c0 c0Var = (ug.c0) obj;
        ag.c cVar = (ag.c) obj2;
        switch (this.f4482a) {
            case 0:
                break;
            case 1:
                break;
            case 2:
                break;
        }
        return ((o2) create(c0Var, cVar)).invokeSuspend(vf.r.f34459a);
    }

    @Override // cg.a
    public final Object invokeSuspend(Object obj) {
        int i4 = this.f4482a;
        File file = this.f4483b;
        switch (i4) {
            case 0:
                bg.a aVar = bg.a.f2840a;
                n5.y(obj);
                return d.m(file, AndroidStaticDeviceInfoDataSource.ALGORITHM_SHA1, new af.w0(8));
            case 1:
                bg.a aVar2 = bg.a.f2840a;
                n5.y(obj);
                File file2 = new File(file, "mods");
                if (!file2.exists()) {
                    return wf.t.f35060a;
                }
                File[] fileArrListFiles = file2.listFiles();
                if (fileArrListFiles == null) {
                    throw new IllegalArgumentException("Required value was null.");
                }
                ArrayList arrayList = new ArrayList();
                int i10 = 0;
                for (File file3 : fileArrListFiles) {
                    if (file3.isFile() && hg.l.v(file3).equalsIgnoreCase("jar")) {
                        arrayList.add(file3);
                    }
                }
                ArrayList arrayList2 = new ArrayList(wf.n.T(arrayList, 10));
                int size = arrayList.size();
                while (i10 < size) {
                    Object obj2 = arrayList.get(i10);
                    i10++;
                    arrayList2.add(((File) obj2).getName());
                }
                return wf.m.G0(arrayList2);
            case 2:
                bg.a aVar3 = bg.a.f2840a;
                n5.y(obj);
                return Boolean.valueOf(file.delete());
            default:
                bg.a aVar4 = bg.a.f2840a;
                n5.y(obj);
                ag.h context = getContext();
                sg.i iVar = yk.f5393a;
                return yk.h(file, new lf.l5(context, 1));
        }
    }
}
