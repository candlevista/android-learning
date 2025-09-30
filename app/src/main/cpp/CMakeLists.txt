
# Sets the minimum version of CMake required to build the native library.
cmake_minimum_required(VERSION 3.10.2)


# Declares and names the project.
project("android_demo")

set(my_lib_path ${CMAKE_SOURCE_DIR}/../../../libs) #定义变量my_lib_path，${CMAKE_SOURCE_DIR}为当前CMakeList.txt所在路径

# 打印功能，在.cxx/cmake/debug/armeabi-v7a/cmake_build_output.txt里面会有显示。
MESSAGE(STATUS "Current Path: ${CMAKE_SOURCE_DIR}")
# ${CMAKE_ANDROID_ARCH_ABI}\nINCLUDE_PATH: ${my_lib_path}/include")

set(CMAKE_CXX_FLAGS "${CMAKE_CXX_FLAGS} -std=gnu++11")
include_directories("${my_lib_path}/include"}) #包含的头文件路径

############################ 链接库 方式1（有问题，不能用，库没法引入） ########################################

#link_directories("${my_lib_path}/${ANDROID_ABI}")   # ${ANDROID_ABI}代表架构版本
#link_libraries(
#avcodec
#avformat
#swscale
#avutil
#avfilter
#swresample
#avdevice
#)

############################ 链接库 方式2 ########################################

# 3. 添加ffmpeg相关的so库
add_library( avutil
        SHARED
        IMPORTED )
set_target_properties( avutil
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libavutil.so )

add_library( swresample
        SHARED
        IMPORTED )
set_target_properties( swresample
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libswresample.so )

add_library( avcodec
        SHARED
        IMPORTED )
set_target_properties( avcodec
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libavcodec.so )

add_library( avfilter
        SHARED
        IMPORTED)
set_target_properties( avfilter
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libavfilter.so )

add_library( swscale
        SHARED
        IMPORTED)
set_target_properties( swscale
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libswscale.so )

add_library( avformat
        SHARED
        IMPORTED)
set_target_properties( avformat
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libavformat.so )

add_library( avdevice
        SHARED
        IMPORTED)
set_target_properties( avdevice
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libavdevice.so )

add_library( avresample
        SHARED
        IMPORTED)
set_target_properties( avresample
        PROPERTIES IMPORTED_LOCATION
        ${my_lib_path}/${ANDROID_ABI}/libavresample.so )

############################ 链接库 end ########################################


find_library( # Sets the name of the path variable.
log-lib
log )

add_library(
ffmpeg
SHARED
com_jni_FFmpeg.c
)


target_link_libraries( # Specifies the target library.
ffmpeg
# Links the target library to the log library
# included in the NDK.
avcodec
avformat
swscale
avutil
avfilter
swresample
avdevice
avresample
${log-lib} )


