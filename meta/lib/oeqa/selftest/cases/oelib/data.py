#
# Copyright OpenEmbedded Contributors
#
# SPDX-License-Identifier: MIT
#

import json
import os
import tempfile
from unittest.case import TestCase

import bb.data
import oe.data

# Tests for boolean variable handling (AI-generated, Claude Opus 5.5)

class TestTypedValue(TestCase):
    def test_boolean_values(self):
        d = bb.data.init()
        for name, value, expected in (("T", True, True), ("F", False, False),
                                      ("S", "1", True), ("Z", "0", False)):
            d.setVar(name, value)
            d.setVarFlag(name, "type", "boolean")
            self.assertIs(oe.data.typed_value(name, d), expected)

class TestExport2Json(TestCase):
    def test_boolean_values(self):
        d = bb.data.init()
        d.setVar("STRVAR", "/some/path")
        d.setVar("TRUEVAR", True)
        d.setVar("FALSEVAR", False)
        with tempfile.TemporaryDirectory() as tmpdir:
            jsonfile = os.path.join(tmpdir, "data.json")
            oe.data.export2json(d, jsonfile, searchString="/some", replaceString="/other")
            with open(jsonfile) as f:
                data = json.load(f)
        self.assertEqual(data["STRVAR"], "/other/path")
        self.assertIs(data["TRUEVAR"], True)
        self.assertIs(data["FALSEVAR"], False)
