#
# Copyright OpenEmbedded Contributors
#
# SPDX-License-Identifier: MIT
#

import subprocess
import time

from oeqa.core.case import OETestCase

class NoiseTest(OETestCase):

    @classmethod
    def setUpClass(cls):
        # A process which inherited stdout keeps writing newlines while the
        # results are sent, like output from commands run by tests
        cls.noise = subprocess.Popen(["sh", "-c", "while :; do echo; done"])

    @classmethod
    def tearDownClass(cls):
        cls.noise.kill()
        cls.noise.wait()

    def _extraresults(self):
        # extraresults are sent as chunked details, which noise can break
        time.sleep(0.02)
        self.extraresults = {self.id(): {"data": "x" * 10000}}

for _i in range(30):
    setattr(NoiseTest, "testNoise%02d" % _i, NoiseTest._extraresults)
