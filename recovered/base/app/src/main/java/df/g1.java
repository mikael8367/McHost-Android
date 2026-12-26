package df;

import cf.n5;
import cf.oj;
import cf.t5;
import cf.th;
import cf.v5;
import com.google.protobuf.CodedOutputStream;
import java.io.File;
import java.io.InputStream;
import java.security.MessageDigest;
import java.util.Collection;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public abstract class g1 {

    /* JADX INFO: renamed from: a, reason: collision with root package name */
    public static final Object f19878a;

    /* JADX INFO: renamed from: b, reason: collision with root package name */
    public static final List f19879b;

    static {
        Map mapP0 = wf.z.p0(new vf.g("dh_sqlite/core/NativeDB.class", "960df7a2063215e4bb4f7b12e92d1e0c5b9ad4e14b021635e326ead879d5102d"), new vf.g("dh_sqlite/core/DB.class", "a54820227e5894ba9fe703ccbceacf2b37dd0cd4bfb056af09a67304c44db1ed"), new vf.g("dh_sqlite/SQLiteJDBCLoader.class", "bd89d35f549fdcc0c591d2e7622ec35e046c9889e7669f4e1ccbe547a792ab03"), new vf.g("dh_sqlite/JDBC.class", "a9426bea1d943850908c7656233a80b00149ace292ccb55ebfb7368dff5fac5c"), new vf.g("dh_sqlite/util/OSInfo.class", "220df2846c84f7c2520ad2b340e6e9fc3c32bd675421dcea846fd374edcc4c9e"), new vf.g("sqlite-jdbc.properties", "c55664bcee46aa59aec44a016dfde6f8b3602765baea2c5939d716fe12e19505"));
        f19878a = mapP0;
        f19879b = th.F(mapP0, wf.z.t0(mapP0, wf.z.p0(new vf.g("dh_sqlite/core/NativeDB.class", "553ec2045ee0e4f261667e62c600b88e5ed07f808bbff871d809675b7c070c1c"), new vf.g("dh_sqlite/core/DB.class", "547880b5dffbec4342100268b6fda599241aeab8494c0760ef5d27e9031be50c"))));
    }

    /* JADX WARN: Code duplicated, block: B:114:0x00a0 A[EDGE_INSN: B:114:0x00a0->B:34:0x00a0 BREAK  A[LOOP:0: B:19:0x0049->B:116:0x0049], SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:115:0x0081 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:117:0x0049 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:121:0x0167 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:122:0x00fc A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:123:0x0164 A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:126:0x018b A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:127:0x0188 A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:128:? A[LOOP:3: B:88:0x0176->B:128:?, LOOP_END, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:130:0x00dd A[SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:131:0x00d2 A[ADDED_TO_REGION, SYNTHETIC] */
    /* JADX WARN: Code duplicated, block: B:22:0x0052 A[Catch: all -> 0x0037, TRY_ENTER, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:24:0x0067 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:26:0x0076  */
    /* JADX WARN: Code duplicated, block: B:31:0x0091 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:32:0x0096  */
    /* JADX WARN: Code duplicated, block: B:35:0x00a2 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:36:0x00a6 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:41:0x00ba A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:44:0x00c4 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:47:0x00d3 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:53:0x00f0 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:56:0x0100 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:58:0x0108  */
    /* JADX WARN: Code duplicated, block: B:84:0x016b A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:87:0x0172 A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Code duplicated, block: B:90:0x017c A[Catch: all -> 0x0037, TryCatch #1 {all -> 0x0037, blocks: (B:4:0x0006, B:6:0x0010, B:10:0x001f, B:12:0x0023, B:13:0x002f, B:14:0x0036, B:17:0x003a, B:18:0x003e, B:19:0x0049, B:22:0x0052, B:24:0x0067, B:27:0x0077, B:29:0x0081, B:31:0x0091, B:33:0x0097, B:35:0x00a2, B:36:0x00a6, B:38:0x00b0, B:50:0x00dd, B:51:0x00ea, B:53:0x00f0, B:55:0x00fc, B:56:0x0100, B:60:0x010f, B:74:0x013b, B:75:0x013f, B:79:0x0160, B:80:0x0163, B:81:0x0164, B:82:0x0167, B:84:0x016b, B:93:0x018b, B:87:0x0172, B:88:0x0176, B:90:0x017c, B:92:0x0188, B:41:0x00ba, B:42:0x00be, B:44:0x00c4, B:49:0x00d9, B:47:0x00d3, B:62:0x011b, B:63:0x011e, B:65:0x0124, B:67:0x0127, B:70:0x012c, B:71:0x0130, B:73:0x0139, B:77:0x015e), top: B:109:0x0006, outer: #2, inners: #3, #4 }] */
    /* JADX WARN: Type inference failed for: r9v0, types: [java.lang.Object, java.util.Map] */
    public static f1 a(File file) {
        Object objI;
        Enumeration enumerationK;
        HashMap map;
        boolean z2;
        boolean zHasMoreElements;
        ?? r10;
        Set setKeySet;
        Iterator it;
        Integer num;
        HashMap map2;
        Iterator it2;
        List list;
        Iterator it3;
        String str;
        ZipEntry zipEntryI;
        long size;
        MessageDigest messageDigest;
        InputStream inputStreamQ;
        ZipEntry zipEntry;
        String name;
        Integer num2;
        int iIntValue;
        String name2;
        try {
            v5 v5VarP = t5.p(file);
            try {
                if (v5VarP.X() > 65536) {
                    long length = file.length();
                    if (1 > length || length >= 268435457) {
                        objI = f1.f19849c;
                    } else {
                        ZipFile zipFile = v5VarP.f5068a;
                        if (zipFile == null) {
                            throw new IllegalArgumentException("Required value was null.");
                        }
                        cf.v.E(zipFile.size(), zipFile.entries());
                        enumerationK = v5VarP.k();
                        map = new HashMap();
                        z2 = false;
                        while (true) {
                            zHasMoreElements = enumerationK.hasMoreElements();
                            r10 = f19878a;
                            if (zHasMoreElements) {
                                break;
                            }
                            zipEntry = (ZipEntry) enumerationK.nextElement();
                            name = zipEntry.getName();
                            kotlin.jvm.internal.m.e(name, "getName(...)");
                            if (sg.r.Y(name, "dh_sqlite/", false)) {
                                name2 = zipEntry.getName();
                                kotlin.jvm.internal.m.e(name2, "getName(...)");
                                if (sg.r.P(name2, ".class", false)) {
                                    z2 = true;
                                }
                            }
                            if (r10.containsKey(zipEntry.getName())) {
                                String name3 = zipEntry.getName();
                                num2 = (Integer) map.get(zipEntry.getName());
                                if (num2 != null) {
                                    iIntValue = num2.intValue();
                                } else {
                                    iIntValue = 0;
                                }
                                map.put(name3, Integer.valueOf(iIntValue + 1));
                            }
                            objI = n5.i(th);
                        }
                        if (z2) {
                            setKeySet = r10.keySet();
                            if ((setKeySet instanceof Collection) || !setKeySet.isEmpty()) {
                                it = setKeySet.iterator();
                                while (true) {
                                    if (it.hasNext()) {
                                        num = (Integer) map.get((String) it.next());
                                        if (num == null && num.intValue() == 1) {
                                        }
                                        objI = f1.f19849c;
                                    }
                                }
                            }
                            map2 = new HashMap();
                            it2 = r10.keySet().iterator();
                            loop1: while (true) {
                                if (!it2.hasNext()) {
                                    list = f19879b;
                                    if (list != null || !list.isEmpty()) {
                                        it3 = list.iterator();
                                        while (true) {
                                            if (it3.hasNext()) {
                                                if (kotlin.jvm.internal.m.a((Map) it3.next(), map2)) {
                                                    objI = f1.f19848b;
                                                    break;
                                                }
                                            }
                                        }
                                    }
                                    objI = f1.f19849c;
                                    break;
                                }
                                str = (String) it2.next();
                                zipEntryI = v5VarP.I(str);
                                if (zipEntryI == null) {
                                    objI = f1.f19849c;
                                    break;
                                }
                                size = zipEntryI.getSize();
                                if (1 <= size || size >= 65537) {
                                    objI = f1.f19849c;
                                    break;
                                }
                                messageDigest = MessageDigest.getInstance("SHA-256");
                                inputStreamQ = v5VarP.Q(zipEntryI);
                                try {
                                    byte[] bArr = new byte[CodedOutputStream.DEFAULT_BUFFER_SIZE];
                                    int i4 = 0;
                                    while (true) {
                                        int i10 = inputStreamQ.read(bArr);
                                        if (i10 >= 0) {
                                            i4 += i10;
                                            if (i4 > 65536) {
                                                objI = f1.f19849c;
                                            } else {
                                                messageDigest.update(bArr, 0, i10);
                                            }
                                        } else if (i4 != zipEntryI.getSize()) {
                                            objI = f1.f19849c;
                                        } else {
                                            inputStreamQ.close();
                                            byte[] bArrDigest = messageDigest.digest();
                                            kotlin.jvm.internal.m.e(bArrDigest, "digest(...)");
                                            map2.put(str, wf.l.N(bArrDigest, "", new oj(29), 30));
                                        }
                                        inputStreamQ.close();
                                        break loop1;
                                    }
                                } catch (Throwable th2) {
                                    try {
                                        throw th2;
                                    } catch (Throwable th3) {
                                        v6.a.e(inputStreamQ, th2);
                                        throw th3;
                                    }
                                }
                            }
                        }
                        objI = f1.f19847a;
                    }
                    v5VarP.close();
                } else {
                    enumerationK = v5VarP.k();
                    map = new HashMap();
                    z2 = false;
                    while (true) {
                        zHasMoreElements = enumerationK.hasMoreElements();
                        r10 = f19878a;
                        if (zHasMoreElements) {
                            break;
                            break;
                        }
                        zipEntry = (ZipEntry) enumerationK.nextElement();
                        name = zipEntry.getName();
                        kotlin.jvm.internal.m.e(name, "getName(...)");
                        if (sg.r.Y(name, "dh_sqlite/", false)) {
                            name2 = zipEntry.getName();
                            kotlin.jvm.internal.m.e(name2, "getName(...)");
                            if (sg.r.P(name2, ".class", false)) {
                                z2 = true;
                            }
                        }
                        if (r10.containsKey(zipEntry.getName())) {
                            String name4 = zipEntry.getName();
                            num2 = (Integer) map.get(zipEntry.getName());
                            if (num2 != null) {
                                iIntValue = num2.intValue();
                            } else {
                                iIntValue = 0;
                            }
                            map.put(name4, Integer.valueOf(iIntValue + 1));
                        }
                        objI = n5.i(th);
                    }
                    if (z2) {
                        objI = f1.f19847a;
                    } else {
                        setKeySet = r10.keySet();
                        if (setKeySet instanceof Collection) {
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    num = (Integer) map.get((String) it.next());
                                    if (num == null) {
                                    }
                                    objI = f1.f19849c;
                                } else {
                                    map2 = new HashMap();
                                    it2 = r10.keySet().iterator();
                                    loop1: while (true) {
                                        if (!it2.hasNext()) {
                                            list = f19879b;
                                            if (list != null) {
                                                it3 = list.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        objI = f1.f19849c;
                                                        break;
                                                    }
                                                    if (kotlin.jvm.internal.m.a((Map) it3.next(), map2)) {
                                                        objI = f1.f19848b;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                it3 = list.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        objI = f1.f19849c;
                                                        break;
                                                    }
                                                    if (kotlin.jvm.internal.m.a((Map) it3.next(), map2)) {
                                                        objI = f1.f19848b;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            str = (String) it2.next();
                                            zipEntryI = v5VarP.I(str);
                                            if (zipEntryI == null) {
                                                size = zipEntryI.getSize();
                                                if (1 <= size) {
                                                }
                                                objI = f1.f19849c;
                                                break;
                                            }
                                            objI = f1.f19849c;
                                            break;
                                        }
                                        inputStreamQ.close();
                                        byte[] bArrDigest2 = messageDigest.digest();
                                        kotlin.jvm.internal.m.e(bArrDigest2, "digest(...)");
                                        map2.put(str, wf.l.N(bArrDigest2, "", new oj(29), 30));
                                    }
                                }
                            }
                        } else {
                            it = setKeySet.iterator();
                            while (true) {
                                if (it.hasNext()) {
                                    num = (Integer) map.get((String) it.next());
                                    if (num == null) {
                                    }
                                    objI = f1.f19849c;
                                } else {
                                    map2 = new HashMap();
                                    it2 = r10.keySet().iterator();
                                    loop1: while (true) {
                                        if (!it2.hasNext()) {
                                            list = f19879b;
                                            if (list != null) {
                                                it3 = list.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        objI = f1.f19849c;
                                                        break;
                                                    }
                                                    if (kotlin.jvm.internal.m.a((Map) it3.next(), map2)) {
                                                        objI = f1.f19848b;
                                                        break;
                                                    }
                                                }
                                            } else {
                                                it3 = list.iterator();
                                                while (true) {
                                                    if (it3.hasNext()) {
                                                        objI = f1.f19849c;
                                                        break;
                                                    }
                                                    if (kotlin.jvm.internal.m.a((Map) it3.next(), map2)) {
                                                        objI = f1.f19848b;
                                                        break;
                                                    }
                                                }
                                            }
                                        } else {
                                            str = (String) it2.next();
                                            zipEntryI = v5VarP.I(str);
                                            if (zipEntryI == null) {
                                                size = zipEntryI.getSize();
                                                if (1 <= size) {
                                                }
                                                objI = f1.f19849c;
                                                break;
                                            }
                                            objI = f1.f19849c;
                                            break;
                                        }
                                        inputStreamQ.close();
                                        byte[] bArrDigest3 = messageDigest.digest();
                                        kotlin.jvm.internal.m.e(bArrDigest3, "digest(...)");
                                        map2.put(str, wf.l.N(bArrDigest3, "", new oj(29), 30));
                                    }
                                }
                            }
                        }
                    }
                    v5VarP.close();
                }
            } catch (Throwable th4) {
                try {
                    throw th4;
                } catch (Throwable th5) {
                    v6.a.e(v5VarP, th4);
                    throw th5;
                }
            }
        } catch (Throwable th6) {
            objI = n5.i(th6);
        }
        Object obj = f1.f19849c;
        if (objI instanceof vf.h) {
            objI = obj;
        }
        return (f1) objI;
    }
}
