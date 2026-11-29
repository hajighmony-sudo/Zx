#!/usr/bin/env bash
set -euo pipefail

# Deprecated recovery helper.
# Source restoration and global in-place substitutions are intentionally disabled:
# they can overwrite manual edits and affect unrelated VPN engines.
echo "Recovery helper is disabled to protect GP source and manual changes."
echo "No files were modified."
