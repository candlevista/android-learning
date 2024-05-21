#include <android/log.h>
#include "com_jni_FFmpeg.h"
#include <stdlib.h>
#include <stdbool.h>
#include <stdio.h>
#include "libavcodec/avcodec.h"
#include "libavformat/avformat.h"
#include "libavfilter/avfilter.h"

//logcat打印并返回一个当前FFmpeg的配置的字符串。
JNIEXPORT jstring JNICALL Java_com_jni_FFmpeg_run(JNIEnv *env, jclass obj){
    const char *conf = avcodec_configuration();
    __android_log_print(ANDROID_LOG_INFO, "JNI", "avcodec_configuration: %s", conf);
    return (*env)->NewStringUTF(env, conf);
}

