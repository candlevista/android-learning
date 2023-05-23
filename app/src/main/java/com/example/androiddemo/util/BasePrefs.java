/**
 * Preferences工具类
 */
package com.example.androiddemo.util;

import android.content.Context;
import android.content.SharedPreferences;
import android.text.TextUtils;
import android.util.Base64;


import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;

public class BasePrefs {

    private SharedPreferences prefs;
    private SharedPreferences.Editor editor;

    protected BasePrefs(Context context, String prefsName) {
        if (context != null) {
            prefs = context.getSharedPreferences(prefsName, Context.MODE_PRIVATE);
        }
    }

    public boolean getBoolean(String key, boolean defValue) {
        if (prefs != null) {
            return prefs.getBoolean(key, defValue);
        } else {
            return false;
        }
    }

    public float getFloat(String key, float defValue) {
        if (prefs != null) {
            return prefs.getFloat(key, defValue);
        } else {
            return 0;
        }
    }

    public int getInt(String key, int defValue) {
        if (prefs != null) {
            return prefs.getInt(key, defValue);
        } else {
            return 0;
        }
    }

    public long getLong(String key, long defValue) {
        if (prefs != null) {
            return prefs.getLong(key, defValue);
        } else {
            return 0;
        }
    }

    public String getString(String key, String defValue) {
        if (prefs != null) {
            return prefs.getString(key, defValue);
        } else {
            return "";
        }
    }

    public Object getObject(String key) {
        try {
            String stringBase64 = prefs.getString(key, "");
            if (TextUtils.isEmpty(stringBase64))
                return null;

            byte[] base64Bytes = Base64.decode(stringBase64.getBytes(), Base64.DEFAULT);
            ByteArrayInputStream bais = new ByteArrayInputStream(base64Bytes);
            ObjectInputStream ois = new ObjectInputStream(bais);
            return ois.readObject();
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    public void putBoolean(String key, boolean v) {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.putBoolean(key, v);
        save();
    }

    public void putFloat(String key, float v) {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.putFloat(key, v);
        save();
    }

    public void putInt(String key, int v) {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.putInt(key, v);
        save();
    }

    public void putLong(String key, long v) {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.putLong(key, v);
        save();
    }

    public void putString(String key, String v) {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.putString(key, v);
        save();
    }

    public void putObject(String key, Object obj) {
        ensureEditorAvailability();
        try {
            ByteArrayOutputStream baos = new ByteArrayOutputStream();
            ObjectOutputStream oos = new ObjectOutputStream(baos);
            oos.writeObject(obj);

            String stringBase64 = new String(Base64.encode(baos.toByteArray(), Base64.DEFAULT));
            editor.putString(key, stringBase64);
            save();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    public void save() {
        if (editor != null) {
            editor.commit();
        }
    }

    private void ensureEditorAvailability() {
        if (prefs == null) {
            return;
        }
        if (editor == null) {
            editor = prefs.edit();
        }
    }

    public void remove(String key) {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.remove(key);
        save();
    }

    public void clear() {
        ensureEditorAvailability();
        if (editor == null) {
            return;
        }
        editor.clear();
        save();
    }
}
