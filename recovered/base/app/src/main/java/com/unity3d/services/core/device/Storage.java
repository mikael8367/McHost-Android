package com.unity3d.services.core.device;

import com.unity3d.services.core.log.DeviceLog;
import com.unity3d.services.core.misc.JsonStorage;
import com.unity3d.services.core.misc.Utilities;
import java.io.File;
import java.io.FileNotFoundException;
import java.util.Iterator;
import java.util.List;
import kg.c;
import kotlin.jvm.internal.g;
import kotlin.jvm.internal.m;
import org.json.JSONObject;
import sg.a;
import wf.t;
import xg.h1;
import xg.k;
import xg.q0;

/* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
/* JADX INFO: loaded from: classes2.dex */
public class Storage extends JsonStorage {
    public static final Companion Companion = new Companion(null);
    private static final q0 onStorageEventCallbacks = k.c(t.f35060a);
    private final String _targetFileName;
    private final StorageManager.StorageType type;

    /* JADX INFO: compiled from: r8-map-id-826fb45555b2898de9c18899e3283b13529c0addcdd94d66da0b95bebc33d41d */
    public static final class Companion {
        public /* synthetic */ Companion(g gVar) {
            this();
        }

        public final void addStorageEventCallback(c callback) {
            h1 h1Var;
            Object value;
            m.f(callback, "callback");
            q0 q0Var = Storage.onStorageEventCallbacks;
            do {
                h1Var = (h1) q0Var;
                value = h1Var.getValue();
            } while (!h1Var.i(value, wf.m.B0((List) value, callback)));
        }

        public final void removeStorageEventCallback(c callback) {
            h1 h1Var;
            Object value;
            m.f(callback, "callback");
            q0 q0Var = Storage.onStorageEventCallbacks;
            do {
                h1Var = (h1) q0Var;
                value = h1Var.getValue();
            } while (!h1Var.i(value, wf.m.z0((List) value, callback)));
        }

        private Companion() {
        }
    }

    public Storage(String _targetFileName, StorageManager.StorageType type) {
        m.f(_targetFileName, "_targetFileName");
        m.f(type, "type");
        this._targetFileName = _targetFileName;
        this.type = type;
    }

    public synchronized boolean clearStorage() {
        clearData();
        return new File(this._targetFileName).delete();
    }

    public final StorageManager.StorageType getType() {
        return this.type;
    }

    public final synchronized boolean initStorage() {
        readStorage();
        super.initData();
        return true;
    }

    public synchronized boolean readStorage() {
        boolean z2 = false;
        try {
            try {
                byte[] fileBytes = Utilities.readFileBytes(new File(this._targetFileName));
                if (fileBytes == null) {
                    return false;
                }
                setData(new JSONObject(new String(fileBytes, a.f32172a)));
                z2 = true;
            } catch (FileNotFoundException e10) {
                DeviceLog.debug("Storage JSON file not found in local cache:", e10);
            }
        } catch (Exception e11) {
            DeviceLog.debug("Failed to read storage JSON file:", e11);
        }
        return z2;
    }

    public final synchronized void sendEvent(StorageEvent storageEvent, Object obj) {
        List list = (List) ((h1) onStorageEventCallbacks).getValue();
        if (list.isEmpty()) {
            return;
        }
        m.c(storageEvent);
        StorageEventInfo storageEventInfo = new StorageEventInfo(storageEvent, this.type, obj);
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((c) it.next()).invoke(storageEventInfo);
        }
    }

    public final synchronized boolean storageFileExists() {
        return new File(this._targetFileName).exists();
    }

    public synchronized boolean writeStorage() {
        File file = new File(this._targetFileName);
        if (getData() == null) {
            return false;
        }
        return Utilities.writeFile(file, getData().toString());
    }
}
