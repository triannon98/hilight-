package com.florian.hilightled;

interface ILedService {
    void setColor(int argb);
    void off();
    void destroy() = 16777114;
}