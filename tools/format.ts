import { $ } from "bun";

const files = (await $`git ls-files -- '*.java'`)
  .text()
  .split("\n")
  .filter(Boolean);

if (files.length) {
  await $`java -jar tools/gjf.jar --replace ${files}`;
}
