#version 300 es

// Simple vertex shader for testing
layout (location = 0) in vec3 aPosition;
layout (location = 1) in vec3 aColor;

// Uniforms
uniform mat4 uMVP; // Combined Model-View-Projection matrix

// Output to fragment shader
out vec3 vColor;

void main() {
    gl_Position = uMVP * vec4(aPosition, 1.0);
    vColor = aColor;
}
