package lf;

import android.content.ClipData;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.provider.DocumentsContract;
import java.util.ArrayList;
import java.util.LinkedHashSet;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public final class c0 extends h.a {

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final c0 f26755b = new c0(0);

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f26756a;

    public /* synthetic */ c0(int i4) {
        this.f26756a = i4;
    }

    @Override // h.a
    public final Intent a(Context context, Object obj) {
        switch (this.f26756a) {
            case 0:
                String[] input = (String[]) obj;
                kotlin.jvm.internal.m.f(input, "input");
                Intent type = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", input).putExtra("android.intent.extra.ALLOW_MULTIPLE", true).setType("*/*");
                kotlin.jvm.internal.m.e(type, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                type.putExtra("android.provider.extra.INITIAL_URI", DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:Download"));
                return type;
            default:
                kotlin.jvm.internal.m.f((vf.r) obj, "input");
                Intent intent = new Intent("android.intent.action.OPEN_DOCUMENT");
                intent.addCategory("android.intent.category.OPENABLE");
                intent.setType("*/*");
                intent.putExtra("android.intent.extra.MIME_TYPES", new String[]{"application/java-archive", "application/x-java-archive", "application/zip", "application/x-zip-compressed", "application/x-modrinth-modpack", "application/vnd.modrinth.mrpack", "application/octet-stream"});
                Uri uriBuildDocumentUri = DocumentsContract.buildDocumentUri("com.android.externalstorage.documents", "primary:Download");
                kotlin.jvm.internal.m.e(uriBuildDocumentUri, "buildDocumentUri(...)");
                intent.putExtra("android.provider.extra.INITIAL_URI", uriBuildDocumentUri);
                intent.putExtra("android.intent.extra.LOCAL_ONLY", true);
                return intent;
        }
    }

    @Override // h.a
    public xc.c b(Context context, Object obj) {
        switch (this.f26756a) {
            case 0:
                String[] input = (String[]) obj;
                kotlin.jvm.internal.m.f(input, "input");
                return null;
            default:
                return super.b(context, obj);
        }
    }

    @Override // h.a
    public final Object c(Intent intent, int i4) {
        switch (this.f26756a) {
            case 0:
                if (i4 != -1) {
                    intent = null;
                }
                if (intent != null) {
                    LinkedHashSet linkedHashSet = new LinkedHashSet();
                    Uri data = intent.getData();
                    if (data != null) {
                        linkedHashSet.add(data);
                    }
                    ClipData clipData = intent.getClipData();
                    if (clipData != null || !linkedHashSet.isEmpty()) {
                        if (clipData != null) {
                            int itemCount = clipData.getItemCount();
                            for (int i10 = 0; i10 < itemCount; i10++) {
                                Uri uri = clipData.getItemAt(i10).getUri();
                                if (uri != null) {
                                    linkedHashSet.add(uri);
                                }
                            }
                        }
                        return new ArrayList(linkedHashSet);
                    }
                }
                return wf.t.f35060a;
            default:
                if (i4 != -1 || intent == null) {
                    return null;
                }
                return intent.getData();
        }
    }
}
