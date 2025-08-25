cmake_minimum_required(VERSION 3.31)
project(CardGames C)

set(CMAKE_C_STANDARD 11)
set(JAVA_INCLUDE "$ENV{JAVA_HOME}/include")
set(JAVA_PLATFORM_INCLUDE "$ENV{JAVA_HOME}/include/linux")

# Create shared library (not executable)
add_library(CardGames SHARED
        c/native.c
        c/native.h
)

# Set include directories for the target
target_include_directories(CardGames PRIVATE
        ${CMAKE_CURRENT_SOURCE_DIR}/c
        ${JAVA_INCLUDE}
        ${JAVA_PLATFORM_INCLUDE}
)

# Specify output directory for the shared library
set_target_properties(CardGames PROPERTIES
        LIBRARY_OUTPUT_DIRECTORY "${CMAKE_CURRENT_SOURCE_DIR}/out"
        OUTPUT_NAME "native"
)
