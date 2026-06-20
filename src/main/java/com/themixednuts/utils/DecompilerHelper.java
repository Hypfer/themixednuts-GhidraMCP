package com.themixednuts.utils;

import com.themixednuts.GhidraMcpPlugin;
import ghidra.app.decompiler.DecompInterface;
import ghidra.app.decompiler.DecompileOptions;
import ghidra.framework.options.ToolOptions;
import ghidra.framework.plugintool.PluginTool;
import ghidra.program.model.listing.Program;

public final class DecompilerHelper {

  private DecompilerHelper() {}

  /**
   * Creates a configured DecompInterface with the plugin's decompiler options applied.
   *
   * @param tool the Ghidra plugin tool for reading options
   * @param program the program to decompile
   * @return a configured DecompInterface ready for use
   */
  public static DecompInterface create(PluginTool tool, Program program) {
    DecompInterface decomp = new DecompInterface();
    decomp.setOptions(createOptions(tool));
    decomp.openProgram(program);
    return decomp;
  }

  /**
   * Creates DecompileOptions configured with the plugin's max payload setting.
   *
   * @param tool the Ghidra plugin tool for reading options
   * @return configured DecompileOptions
   */
  public static DecompileOptions createOptions(PluginTool tool) {
    DecompileOptions options = new DecompileOptions();
    int maxPayloadMBytes = getDecompilerMaxPayload(tool);
    options.setMaxPayloadMBytes(maxPayloadMBytes);
    return options;
  }

  /**
   * Returns the configured decompiler max payload in MB from the plugin options.
   *
   * @param tool the Ghidra plugin tool
   * @return max payload in MB
   */
  public static int getDecompilerMaxPayload(PluginTool tool) {
    ToolOptions toolOptions = tool.getOptions(GhidraMcpPlugin.OPTIONS_CATEGORY);
    return toolOptions.getInt(
        GhidraMcpPlugin.DECOMPILER_MAX_PAYLOAD_OPTION,
        GhidraMcpPlugin.DEFAULT_DECOMPILER_MAX_PAYLOAD);
  }
}
