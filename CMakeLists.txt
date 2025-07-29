cmake_minimum_required(VERSION 3.31)
project(CardGames C)

set(CMAKE_C_STANDARD 11)
set(JAVA_INCLUDE "$ENV{JAVA_HOME}/include")
set(JAVA_PLATFORM_INCLUDE "$ENV{JAVA_HOME}/include/linux")

add_executable(CardGames
        c/native.c
        c/native.h
)

# Set include directories for the target
target_include_directories(CardGames PRIVATE
        ${CMAKE_CURRENT_SOURCE_DIR}/c
        ${JAVA_INCLUDE}
        ${JAVA_PLATFORM_INCLUDE}
)
