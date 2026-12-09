package com.sreenivas.authz.internal.common;

public record Result<T>(T data, ErrorCodes code){}
