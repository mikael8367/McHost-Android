package hg;

import java.io.File;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class a extends androidx.datastore.preferences.protobuf.l {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(File file, int i4) {
        super(file, null, "Cannot list files in a directory");
        switch (i4) {
            case 2:
                kotlin.jvm.internal.m.f(file, "file");
                super(file, null, "The source file doesn't exist.");
                break;
            default:
                kotlin.jvm.internal.m.f(file, "file");
                break;
        }
    }
}
