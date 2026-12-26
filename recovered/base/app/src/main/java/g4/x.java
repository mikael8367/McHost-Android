package g4;

import android.content.Context;
import android.content.Intent;
import android.content.IntentSender;
import android.os.Bundle;
import android.util.Log;
import com.journeyapps.barcodescanner.CaptureActivity;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.Map;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes.dex */
public final class x extends h.a {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public final /* synthetic */ int f22055a;

    public /* synthetic */ x(int i4) {
        this.f22055a = i4;
    }

    @Override // h.a
    public final Intent a(Context context, Object obj) {
        Bundle bundleExtra;
        switch (this.f22055a) {
            case 0:
                g.k kVar = (g.k) obj;
                Intent intent = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST");
                Intent intent2 = kVar.f21811b;
                if (intent2 != null && (bundleExtra = intent2.getBundleExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE")) != null) {
                    intent.putExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE", bundleExtra);
                    intent2.removeExtra("androidx.activity.result.contract.extra.ACTIVITY_OPTIONS_BUNDLE");
                    if (intent2.getBooleanExtra("androidx.fragment.extra.ACTIVITY_OPTIONS_BUNDLE", false)) {
                        IntentSender intentSender = kVar.f21810a;
                        kotlin.jvm.internal.m.f(intentSender, "intentSender");
                        kVar = new g.k(intentSender, null, kVar.f21812c, kVar.f21813d);
                    }
                }
                intent.putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", kVar);
                if (c0.G(2)) {
                    Log.v("FragmentManager", "CreateIntent created the following intent: " + intent);
                }
                return intent;
            case 1:
                String input = (String) obj;
                kotlin.jvm.internal.m.f(input, "input");
                Intent type = new Intent("android.intent.action.GET_CONTENT").addCategory("android.intent.category.OPENABLE").setType(input);
                kotlin.jvm.internal.m.e(type, "Intent(Intent.ACTION_GET…          .setType(input)");
                return type;
            case 2:
                String[] input2 = (String[]) obj;
                kotlin.jvm.internal.m.f(input2, "input");
                Intent type2 = new Intent("android.intent.action.OPEN_DOCUMENT").putExtra("android.intent.extra.MIME_TYPES", input2).setType("*/*");
                kotlin.jvm.internal.m.e(type2, "Intent(Intent.ACTION_OPE…          .setType(\"*/*\")");
                return type2;
            case 3:
                String[] input3 = (String[]) obj;
                kotlin.jvm.internal.m.f(input3, "input");
                Intent intentPutExtra = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", input3);
                kotlin.jvm.internal.m.e(intentPutExtra, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra;
            case 4:
                String input4 = (String) obj;
                kotlin.jvm.internal.m.f(input4, "input");
                Intent intentPutExtra2 = new Intent("androidx.activity.result.contract.action.REQUEST_PERMISSIONS").putExtra("androidx.activity.result.contract.extra.PERMISSIONS", new String[]{input4});
                kotlin.jvm.internal.m.e(intentPutExtra2, "Intent(ACTION_REQUEST_PE…EXTRA_PERMISSIONS, input)");
                return intentPutExtra2;
            case 5:
                Intent input5 = (Intent) obj;
                kotlin.jvm.internal.m.f(input5, "input");
                return input5;
            case 6:
                g.k input6 = (g.k) obj;
                kotlin.jvm.internal.m.f(input6, "input");
                Intent intentPutExtra3 = new Intent("androidx.activity.result.contract.action.INTENT_SENDER_REQUEST").putExtra("androidx.activity.result.contract.extra.INTENT_SENDER_REQUEST", input6);
                kotlin.jvm.internal.m.e(intentPutExtra3, "Intent(ACTION_INTENT_SEN…NT_SENDER_REQUEST, input)");
                return intentPutExtra3;
            default:
                se.t tVar = (se.t) obj;
                tVar.getClass();
                if (tVar.f32160c == null) {
                    tVar.f32160c = CaptureActivity.class;
                }
                Intent intent3 = new Intent(context, (Class<?>) tVar.f32160c);
                intent3.setAction("com.google.zxing.client.android.SCAN");
                if (tVar.f32159b != null) {
                    StringBuilder sb2 = new StringBuilder();
                    for (String str : tVar.f32159b) {
                        if (sb2.length() > 0) {
                            sb2.append(',');
                        }
                        sb2.append(str);
                    }
                    intent3.putExtra("SCAN_FORMATS", sb2.toString());
                }
                intent3.addFlags(67108864);
                intent3.addFlags(524288);
                for (Map.Entry entry : tVar.f32158a.entrySet()) {
                    String str2 = (String) entry.getKey();
                    Object value = entry.getValue();
                    if (value instanceof Integer) {
                        intent3.putExtra(str2, (Integer) value);
                    } else if (value instanceof Long) {
                        intent3.putExtra(str2, (Long) value);
                    } else if (value instanceof Boolean) {
                        intent3.putExtra(str2, (Boolean) value);
                    } else if (value instanceof Double) {
                        intent3.putExtra(str2, (Double) value);
                    } else if (value instanceof Float) {
                        intent3.putExtra(str2, (Float) value);
                    } else if (value instanceof Bundle) {
                        intent3.putExtra(str2, (Bundle) value);
                    } else if (value instanceof int[]) {
                        intent3.putExtra(str2, (int[]) value);
                    } else if (value instanceof long[]) {
                        intent3.putExtra(str2, (long[]) value);
                    } else if (value instanceof boolean[]) {
                        intent3.putExtra(str2, (boolean[]) value);
                    } else if (value instanceof double[]) {
                        intent3.putExtra(str2, (double[]) value);
                    } else if (value instanceof float[]) {
                        intent3.putExtra(str2, (float[]) value);
                    } else if (value instanceof String[]) {
                        intent3.putExtra(str2, (String[]) value);
                    } else {
                        intent3.putExtra(str2, value.toString());
                    }
                }
                return intent3;
        }
    }

    @Override // h.a
    public xc.c b(Context context, Object obj) {
        switch (this.f22055a) {
            case 1:
                String input = (String) obj;
                kotlin.jvm.internal.m.f(input, "input");
                return null;
            case 2:
                String[] input2 = (String[]) obj;
                kotlin.jvm.internal.m.f(input2, "input");
                return null;
            case 3:
                String[] input3 = (String[]) obj;
                kotlin.jvm.internal.m.f(input3, "input");
                if (input3.length == 0) {
                    return new xc.c(wf.u.f35061a, 13);
                }
                for (String str : input3) {
                    if (u2.b.a(context, str) != 0) {
                        return null;
                    }
                }
                int iJ0 = wf.a0.j0(input3.length);
                if (iJ0 < 16) {
                    iJ0 = 16;
                }
                LinkedHashMap linkedHashMap = new LinkedHashMap(iJ0);
                for (String str2 : input3) {
                    linkedHashMap.put(str2, Boolean.TRUE);
                }
                return new xc.c(linkedHashMap, 13);
            case 4:
                String input4 = (String) obj;
                kotlin.jvm.internal.m.f(input4, "input");
                if (u2.b.a(context, input4) == 0) {
                    return new xc.c(Boolean.TRUE, 13);
                }
                return null;
            default:
                return super.b(context, obj);
        }
    }

    @Override // h.a
    public final Object c(Intent intent, int i4) {
        switch (this.f22055a) {
            case 0:
                return new g.a(intent, i4);
            case 1:
                Intent intent2 = i4 == -1 ? intent : null;
                if (intent2 != null) {
                    return intent2.getData();
                }
                return null;
            case 2:
                Intent intent3 = i4 == -1 ? intent : null;
                if (intent3 != null) {
                    return intent3.getData();
                }
                return null;
            case 3:
                if (i4 == -1 && intent != null) {
                    String[] stringArrayExtra = intent.getStringArrayExtra("androidx.activity.result.contract.extra.PERMISSIONS");
                    int[] intArrayExtra = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                    if (intArrayExtra != null && stringArrayExtra != null) {
                        ArrayList arrayList = new ArrayList(intArrayExtra.length);
                        for (int i10 : intArrayExtra) {
                            arrayList.add(Boolean.valueOf(i10 == 0));
                        }
                        return wf.z.x0(wf.m.U0(wf.l.H(stringArrayExtra), arrayList));
                    }
                }
                return wf.u.f35061a;
            case 4:
                if (intent == null || i4 != -1) {
                    return Boolean.FALSE;
                }
                int[] intArrayExtra2 = intent.getIntArrayExtra("androidx.activity.result.contract.extra.PERMISSION_GRANT_RESULTS");
                boolean z2 = false;
                if (intArrayExtra2 != null) {
                    for (int i11 : intArrayExtra2) {
                        if (i11 == 0) {
                            z2 = true;
                        }
                    }
                }
                return Boolean.valueOf(z2);
            case 5:
                return new g.a(intent, i4);
            case 6:
                return new g.a(intent, i4);
            default:
                if (i4 != -1) {
                    return new se.s(null, null, null, null, null, null, intent);
                }
                String stringExtra = intent.getStringExtra("SCAN_RESULT");
                String stringExtra2 = intent.getStringExtra("SCAN_RESULT_FORMAT");
                byte[] byteArrayExtra = intent.getByteArrayExtra("SCAN_RESULT_BYTES");
                int intExtra = intent.getIntExtra("SCAN_RESULT_ORIENTATION", Integer.MIN_VALUE);
                return new se.s(stringExtra, stringExtra2, byteArrayExtra, intExtra == Integer.MIN_VALUE ? null : Integer.valueOf(intExtra), intent.getStringExtra("SCAN_RESULT_ERROR_CORRECTION_LEVEL"), intent.getStringExtra("SCAN_RESULT_IMAGE_PATH"), intent);
        }
    }

    public /* synthetic */ x(int i4, boolean z2) {
        this.f22055a = i4;
    }
}
