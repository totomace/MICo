#version 300 es
precision mediump float;

// Input from vertex shader
in vec3 vColor;

// Output color
out vec4 FragColor;

void main() {
    FragColor = vec4(vColor, 1.0);
}
