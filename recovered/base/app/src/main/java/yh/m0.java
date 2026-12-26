package yh;

import java.io.IOException;
import java.nio.channels.FileChannel;
import java.util.function.Consumer;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final /* synthetic */ class m0 implements Consumer {
    @Override // java.util.function.Consumer
    public final void accept(Object obj) {
        FileChannel fileChannel = (FileChannel) obj;
        byte[] bArr = di.c.f20336a;
        if (fileChannel != null) {
            try {
                fileChannel.close();
            } catch (IOException unused) {
            }
        }
    }
}
