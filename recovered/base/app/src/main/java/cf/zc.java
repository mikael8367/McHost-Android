package cf;

import android.content.Context;
import com.fatfrog.mchost.R;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Can't remove SSA var: r0v5 cf.zc[], still in use, count: 1, list:
  (r0v5 cf.zc[]) from 0x00fa: INVOKE (r0v5 cf.zc[]) STATIC call: cf.j3.h(java.lang.Enum[]):dg.b A[MD:(java.lang.Enum[]):dg.b (m)] (LINE:251)
	at jadx.core.utils.InsnRemover.removeSsaVar(InsnRemover.java:164)
	at jadx.core.utils.InsnRemover.unbindResult(InsnRemover.java:129)
	at jadx.core.utils.InsnRemover.lambda$unbindInsns$1(InsnRemover.java:101)
	at java.base/java.util.ArrayList.forEach(ArrayList.java:1596)
	at jadx.core.utils.InsnRemover.unbindInsns(InsnRemover.java:100)
	at jadx.core.utils.InsnRemover.removeAllAndUnbind(InsnRemover.java:257)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:187)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:102)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class zc {
    NO_NETWORK(R.string.paper_err_no_network, "No internet connection. Connect and try again."),
    DNS_FAILURE(R.string.paper_err_dns_failure, "Cannot find the Paper download service. Check your connection and DNS."),
    TIMEOUT(R.string.paper_err_timeout, "The Paper download timed out. Please try again."),
    HTTP_ERROR(R.string.paper_err_http_error, "The Paper service returned an error. Please try again later."),
    INVALID_API_RESPONSE(R.string.paper_err_invalid_api_response, "Paper returned unexpected download information. Please try again later."),
    NO_SUPPORTED_PAPER_VERSION(R.string.paper_err_no_supported_paper_version, "No Paper version supported by the bundled Java runtimes is available."),
    NO_STABLE_BUILD(R.string.paper_err_no_stable_build, "No stable Paper build is currently available for this Minecraft version."),
    INVALID_DOWNLOAD_URL(R.string.paper_err_invalid_download_url, "Paper returned an invalid or untrusted download address."),
    DOWNLOAD_CANCELLED(R.string.paper_err_download_cancelled, "Paper installation cancelled. No partial download was installed."),
    INSUFFICIENT_STORAGE(R.string.paper_err_insufficient_storage, "Not enough storage to install Paper. Free some space and try again."),
    CHECKSUM_MISMATCH(R.string.paper_err_checksum_mismatch, "The Paper download failed its security check. Please download again."),
    CORRUPT_JAR(R.string.paper_err_corrupt_jar, "The downloaded Paper JAR is incomplete or corrupt. Please try again."),
    FILESYSTEM_ERROR(R.string.paper_err_filesystem_error, "Could not save Paper server files. Check available storage."),
    UNKNOWN_ERROR(R.string.paper_err_unknown_error, "Paper installation failed. Please try again; details are in the app log."),
    PURPUR_NOT_PINNED(R.string.pur_err_not_pinned, "Purpur is not available for this Minecraft version in McHost. Choose another version or Paper.");


    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final int f5430a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public final String f5431b;

    static {
        j3.h(zcVarArr);
    }

    public zc(int i4, String str) {
        super(str, i);
        this.f5430a = i4;
        this.f5431b = str;
    }

    public static zc valueOf(String str) {
        return (zc) Enum.valueOf(zc.class, str);
    }

    public static zc[] values() {
        return (zc[]) N.clone();
    }

    public final String a() {
        Object objI;
        int i4 = this.f5430a;
        String str = this.f5431b;
        Context context = qf.c.f30553c;
        if (context == null) {
            return str;
        }
        try {
            objI = context.getString(i4);
        } catch (Throwable th2) {
            objI = n5.i(th2);
        }
        if (objI instanceof vf.h) {
            objI = null;
        }
        String str2 = (String) objI;
        return str2 == null ? str : str2;
    }
}
