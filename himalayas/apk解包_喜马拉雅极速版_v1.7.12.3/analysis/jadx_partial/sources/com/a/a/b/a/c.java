package com.a.a.b.a;

import android.content.Context;
import android.content.SharedPreferences;
import java.io.BufferedReader;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStreamReader;
import org.json.JSONException;
import org.json.JSONObject;

/* JADX INFO: loaded from: classes.dex */
public final class c {
    public static SharedPreferences C(Context context, String str) {
        return context.getSharedPreferences("hianalytics_" + str + "_" + context.getPackageName(), 0);
    }

    public static JSONObject D(Context context, String str) throws Throwable {
        FileInputStream fileInputStreamOpenFileInput;
        BufferedReader bufferedReader;
        BufferedReader bufferedReader2;
        try {
            try {
                fileInputStreamOpenFileInput = context.openFileInput(d(context, str));
                try {
                    bufferedReader2 = new BufferedReader(new InputStreamReader(fileInputStreamOpenFileInput, "UTF-8"));
                    try {
                        StringBuffer stringBuffer = new StringBuffer("");
                        while (true) {
                            String line = bufferedReader2.readLine();
                            if (line == null) {
                                break;
                            }
                            stringBuffer.append(line);
                        }
                        if (stringBuffer.length() == 0) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e) {
                                e.printStackTrace();
                            }
                            if (fileInputStreamOpenFileInput != null) {
                                try {
                                    fileInputStreamOpenFileInput.close();
                                } catch (IOException e2) {
                                    e2.printStackTrace();
                                }
                            }
                            return null;
                        }
                        JSONObject jSONObject = new JSONObject(stringBuffer.toString());
                        try {
                            bufferedReader2.close();
                        } catch (IOException e3) {
                            e3.printStackTrace();
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException e4) {
                                e4.printStackTrace();
                            }
                        }
                        return jSONObject;
                    } catch (FileNotFoundException unused) {
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e5) {
                                e5.printStackTrace();
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException e6) {
                                e6.printStackTrace();
                            }
                        }
                        return null;
                    } catch (IOException unused2) {
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e7) {
                                e7.printStackTrace();
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException e8) {
                                e8.printStackTrace();
                            }
                        }
                        return null;
                    } catch (JSONException e9) {
                        e = e9;
                        e.printStackTrace();
                        c(context, str);
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e10) {
                                e10.printStackTrace();
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException e11) {
                                e11.printStackTrace();
                            }
                        }
                        return null;
                    } catch (Exception e12) {
                        e = e12;
                        e.printStackTrace();
                        if (bufferedReader2 != null) {
                            try {
                                bufferedReader2.close();
                            } catch (IOException e13) {
                                e13.printStackTrace();
                            }
                        }
                        if (fileInputStreamOpenFileInput != null) {
                            try {
                                fileInputStreamOpenFileInput.close();
                            } catch (IOException e14) {
                                e14.printStackTrace();
                            }
                        }
                        return null;
                    }
                } catch (FileNotFoundException unused3) {
                    bufferedReader2 = null;
                } catch (IOException unused4) {
                    bufferedReader2 = null;
                } catch (JSONException e15) {
                    e = e15;
                    bufferedReader2 = null;
                } catch (Exception e16) {
                    e = e16;
                    bufferedReader2 = null;
                } catch (Throwable th) {
                    th = th;
                    bufferedReader = null;
                    if (bufferedReader != null) {
                        try {
                            bufferedReader.close();
                        } catch (IOException e17) {
                            e17.printStackTrace();
                        }
                    }
                    if (fileInputStreamOpenFileInput == null) {
                        throw th;
                    }
                    try {
                        fileInputStreamOpenFileInput.close();
                        throw th;
                    } catch (IOException e18) {
                        e18.printStackTrace();
                        throw th;
                    }
                }
            } catch (Throwable th2) {
                th = th2;
            }
        } catch (FileNotFoundException unused5) {
            fileInputStreamOpenFileInput = null;
            bufferedReader2 = null;
        } catch (IOException unused6) {
            fileInputStreamOpenFileInput = null;
            bufferedReader2 = null;
        } catch (JSONException e19) {
            e = e19;
            fileInputStreamOpenFileInput = null;
            bufferedReader2 = null;
        } catch (Exception e20) {
            e = e20;
            fileInputStreamOpenFileInput = null;
            bufferedReader2 = null;
        } catch (Throwable th3) {
            th = th3;
            fileInputStreamOpenFileInput = null;
            bufferedReader = null;
        }
    }

    public static void a(Context context, JSONObject jSONObject, String str) {
        FileOutputStream fileOutputStreamOpenFileOutput = null;
        try {
            fileOutputStreamOpenFileOutput = context.openFileOutput(d(context, str), 0);
            fileOutputStreamOpenFileOutput.write(jSONObject.toString().getBytes("UTF-8"));
            fileOutputStreamOpenFileOutput.flush();
        } catch (FileNotFoundException unused) {
        } catch (IOException unused2) {
        } finally {
            if (fileOutputStreamOpenFileOutput != null) {
                try {
                    fileOutputStreamOpenFileOutput.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static void c(Context context, String str) {
        context.deleteFile(d(context, str));
    }

    private static String d(Context context, String str) {
        return "hianalytics_" + str + "_" + context.getPackageName();
    }
}
