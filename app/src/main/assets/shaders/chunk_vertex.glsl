#version 300 es

// Vertex attributes
layout (location = 0) in vec3 aPosition;
layout (location = 1) in vec3 aColor;
layout (location = 2) in vec2 aTexCoord;
layout (location = 3) in vec3 aNormal;

// Uniforms
uniform mat4 uProjection;
uniform mat4 uView;
uniform mat4 uModel;

// Outputs to fragment shader
out vec3 vColor;
out vec2 vTexCoord;
out vec3 vNormal;
out vec3 vFragPos;

void main() {
    vec4 worldPos = uModel * vec4(aPosition, 1.0);
    gl_Position = uProjection * uView * worldPos;
    
    vColor = aColor;
    vTexCoord = aTexCoord;
    vNormal = mat3(transpose(inverse(uModel))) * aNormal;
    vFragPos = worldPos.xyz;
}
