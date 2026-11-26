$input v_coordinates, v_dimensions, v_shader_values, v_shader_values1, v_position, v_gradient_pos, v_gradient_pos2, v_gradient_texture_pos

#include <shader_include.sh>

SAMPLER2D(s_gradient, 0);

uniform vec4 u_origin_flip;

void main() {
  gl_FragColor = gradient(s_gradient, v_gradient_texture_pos, v_gradient_pos, v_gradient_pos2, v_position);
  vec2 flip_mult = vec2(1.0, u_origin_flip.x);
  vec2 point1 = v_shader_values.zw * flip_mult;
  vec2 point2 = v_shader_values1.xy * flip_mult;
  if (v_shader_values.y > 0.5)
    gl_FragColor.a = gl_FragColor.a * flatSegment(v_coordinates, v_dimensions, point1, point2, v_shader_values.x);
  else
    gl_FragColor.a = gl_FragColor.a * joinedSegment(v_coordinates, v_dimensions, point1, point2, v_shader_values.x, v_shader_values1.zw, flip_mult);
}
