package cf;

import java.io.DataOutputStream;
import java.io.IOException;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class uk implements kg.c {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f5040a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vk f5041b;

    public /* synthetic */ uk(vk vkVar, int i4) {
        this.f5040a = i4;
        this.f5041b = vkVar;
    }

    @Override // kg.c
    public final Object invoke(Object obj) throws IOException {
        int i4 = this.f5040a;
        vf.r rVar = vf.r.f34459a;
        vk vkVar = this.f5041b;
        DataOutputStream output = (DataOutputStream) obj;
        switch (i4) {
            case 0:
                kotlin.jvm.internal.m.f(output, "output");
                output.writeUTF("MCHOST_WORLD_BACKUP_3");
                output.writeBoolean(vkVar != null);
                if (vkVar != null) {
                    sg.i iVar = yk.f5393a;
                    output.writeUTF(vkVar.f5123a);
                    output.writeUTF(vkVar.f5124b);
                    output.writeInt(vkVar.f5125c);
                    output.writeInt(vkVar.f5126d);
                    output.writeUTF(vkVar.f5127e);
                }
                break;
            default:
                kotlin.jvm.internal.m.f(output, "output");
                output.writeUTF(vkVar == null ? "MCHOST_WORLD_BACKUP_1" : "MCHOST_WORLD_BACKUP_2");
                if (vkVar != null) {
                    sg.i iVar2 = yk.f5393a;
                    output.writeUTF(vkVar.f5123a);
                    output.writeUTF(vkVar.f5124b);
                    output.writeInt(vkVar.f5125c);
                    output.writeInt(vkVar.f5126d);
                    output.writeUTF(vkVar.f5127e);
                }
                break;
        }
        return rVar;
    }
}
