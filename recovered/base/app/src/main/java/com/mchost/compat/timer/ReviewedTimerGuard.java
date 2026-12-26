package com.mchost.compat.timer;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.util.Enumeration;
import java.util.HexFormat;

/* JADX INFO: loaded from: base.apk:mchost-compat/reviewed-tps-timer-120.jar:com/mchost/compat/timer/ReviewedTimerGuard.class */
public final class ReviewedTimerGuard {
    private ReviewedTimerGuard() {
    }

    public static void verify() {
        try {
            Enumeration<URL> resources = ReviewedTimerGuard.class.getClassLoader().getResources("me/obsilabor/tpshud/server/TpsHudFabricServer.class");
            int i4 = 0;
            while (resources.hasMoreElements()) {
                i4++;
                if (i4 > 1) {
                    throw new IllegalStateException("Duplicate reviewed Timer implementation");
                }
                InputStream inputStreamOpenStream = resources.nextElement().openStream();
                try {
                    byte[] nBytes = inputStreamOpenStream.readNBytes(65537);
                    if (nBytes.length > 65536 || !"b7595c9f1649e2a3fdc4c789c191ccf7d3560f5cf4b8a1ecffab343a36f9ad8d".equals(HexFormat.of().formatHex(MessageDigest.getInstance("SHA-256").digest(nBytes)))) {
                        throw new IllegalStateException("Unreviewed Timer implementation");
                    }
                    if (inputStreamOpenStream != null) {
                        inputStreamOpenStream.close();
                    }
                } catch (Throwable th2) {
                    if (inputStreamOpenStream != null) {
                        try {
                            inputStreamOpenStream.close();
                        } catch (Throwable th3) {
                            th2.addSuppressed(th3);
                        }
                    }
                    throw th2;
                }
            }
            if (i4 != 1) {
                throw new IllegalStateException("Missing reviewed Timer implementation");
            }
        } catch (IOException | NoSuchAlgorithmException e10) {
            throw new IllegalStateException("Cannot verify reviewed Timer", e10);
        }
    }
}
