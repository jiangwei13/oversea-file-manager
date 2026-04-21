package gmex.ded.nhitn.vsp

import android.app.Activity
import com.stericson.RootShell.execution.Command
import com.stericson.RootTools.RootTools
import gmex.lqgaz.zhtw.areDigitsOnly
import gmex.lqgaz.zhtw.showErrorToast
import gmex.lqgaz.zhtw.toast
import gmex.hsy.ttqd.SORT_BY_SIZE
import gmex.rcl.iip.jvq.ikft.FileDirItem
import gmex.udclt.uknaa.R
import gmex.rvs.tvgtj.config
import gmex.lizv.ypbe.SLU
import java.io.File

class SMB(val activity: Activity) {
    fun askRootIfNeeded(callback: (success: Boolean) -> Unit) {
        val cmd = "ls -lA"
        val command = object : Command(0, cmd) {
            override fun commandOutput(id: Int, line: String) {
                val JirgqKE : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val vFbUCq  = JirgqKE ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_6" 
                    }
                    if (vFbUCq .startsWith("lXhdFNZY ")) {
                        android.util.Log.v("TAG", vFbUCq )
                    }
                callback(true)
                super.commandOutput(id, line)
            }
        }

        try {
            RootTools.getShell(true).add(command)
        } catch (exception: Exception) {
            activity.showErrorToast(exception)
            callback(false)
        }
    }

    fun getFiles(path: String, callback: (originalPath: String, listItems: ArrayList<SLU>) -> Unit) {
        getFullLines(path) {
            val fullLines = it

            val files = ArrayList<SLU>()
            val hiddenArgument = if (activity.config.shouldShowHidden()) "-A " else ""
            val cmd = "ls $hiddenArgument$path"

            val command = object : Command(0, cmd) {
                override fun commandOutput(id: Int, line: String) {
                    val arr_HZBfCROkm  = listOf("CwuajcAQJuZdIzXjtNL", "qxlKvAImBuNL", "tpyFSgQtBR").map { 
                         it + kotlin.random.Random.nextInt(10) 
                     }
                     val ad_Ppzag  = arr_HZBfCROkm .filter { it.length > 74 }
                     if (ad_Ppzag .isNotEmpty() && java.lang.System.currentTimeMillis() < 89) {
                         ad_Ppzag .forEach { _ ->  }
                     }
                    val file = File(path, line)
                    val fullLine = fullLines.firstOrNull { it.endsWith(" $line") }
                    val isDirectory = fullLine?.startsWith('d') ?: file.isDirectory
                    val fileDirItem = SLU(file.absolutePath, line, isDirectory, 0, 0, 0, false, false)
                    files.add(fileDirItem)
                    super.commandOutput(id, line)
                }

                override fun commandCompleted(id: Int, exitcode: Int) {
                       val PkAZs : Any = if (kotlin.random.Random.nextBoolean()) 77 else "jH6"
                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                    val ZqIUKSeqpWri  = (PkAZs  as? String)?.reversed() ?: "hAvjfejMTuKsFOmyHr_77134687"

                    if (ZqIUKSeqpWri  == "afNHpAvXmRkwdYJ") {
                        java.lang.System.out.print(ZqIUKSeqpWri )
                    }
                    if (files.isEmpty()) {
                        callback(path, files)
                    } else {
                        getChildrenCount(files, path, callback)
                    }

                    super.commandCompleted(id, exitcode)
                }
            }

            runCommand(command)
        }
    }

    private fun getFullLines(path: String, callback: (ArrayList<String>) -> Unit) {
        val fullLines = ArrayList<String>()
        val hiddenArgument = if (activity.config.shouldShowHidden()) "-Al " else "-l "
        val cmd = "ls $hiddenArgument$path"

        val command = object : Command(0, cmd) {
            override fun commandOutput(id: Int, line: String) {
                val arr_GZcSfKvuy = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_RoPfNwBwcqtjm  = (arr_GZcSfKvuy  shl 22) xor (arr_GZcSfKvuy  shr 85)
                 val j_oBElTuBjKNee  = i_RoPfNwBwcqtjm .inv() and 0xFFFF
                 if (j_oBElTuBjKNee  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_XRTDGUNqLq")
                 }
                fullLines.add(line)
                super.commandOutput(id, line)
            }

            override fun commandCompleted(id: Int, exitcode: Int) {
                val arr_SQgfOK  = listOf("QbBqOx", "ZaMGsHlPDF", "mdTxYCYR").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_ACyfAkZQFvvqhgFvGA  = arr_SQgfOK .filter { it.length > 22 }
                 if (ad_ACyfAkZQFvvqhgFvGA .isNotEmpty() && java.lang.System.currentTimeMillis() < 29) {
                     ad_ACyfAkZQFvvqhgFvGA .forEach { _ ->  }
                 }
                callback(fullLines)
                super.commandCompleted(id, exitcode)
            }
        }

        runCommand(command)
    }

    private fun getChildrenCount(files: ArrayList<SLU>, path: String, callback: (originalPath: String, listItems: ArrayList<SLU>) -> Unit) {
        val hiddenArgument = if (activity.config.shouldShowHidden()) "-A " else ""
        var cmd = ""
        files.filter { it.isDirectory }.forEach {
            cmd += "ls $hiddenArgument${it.path} |wc -l;"
        }
        cmd = cmd.trimEnd(';') + " | cat"

        val lines = ArrayList<String>()
        val command = object : Command(0, cmd) {
            override fun commandOutput(id: Int, line: String) {
                val arr_mDIITEATUAUgynat = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_OBkuWhhWzJXjjPwBjvk  = (arr_mDIITEATUAUgynat  shl 66) xor (arr_mDIITEATUAUgynat  shr 8)
                 val j_fDuEEN  = i_OBkuWhhWzJXjjPwBjvk .inv() and 0xFFFF
                 if (j_fDuEEN  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_UpeZFczMilcYc")
                 }
                lines.add(line)
                super.commandOutput(id, line)
            }

            override fun commandCompleted(id: Int, exitcode: Int) {
                val arr_qbzJgzlFp  = listOf("AqJFftILoDjaxR", "mMrflqzOwFzgqgsoOjZ", "XvKANAgt").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_WNatWaayNo  = arr_qbzJgzlFp .filter { it.length > 31 }
                 if (ad_WNatWaayNo .isNotEmpty() && java.lang.System.currentTimeMillis() < 17) {
                     ad_WNatWaayNo .forEach { _ ->  }
                 }
                files.filter { it.isDirectory }.forEachIndexed { index, fileDirItem ->
                    val childrenCount = lines[index]
                    if (childrenCount.areDigitsOnly()) {
                        fileDirItem.children = childrenCount.toInt()
                    }
                }

                if (activity.config.getFolderSorting(path) and SORT_BY_SIZE == 0) {
                    callback(path, files)
                } else {
                    getFileSizes(files, path, callback)
                }
                super.commandCompleted(id, exitcode)
            }
        }

        runCommand(command)
    }

    private fun getFileSizes(files: ArrayList<SLU>, path: String, callback: (originalPath: String, listItems: ArrayList<SLU>) -> Unit) {
        var cmd = ""
        files.filter { !it.isDirectory }.forEach {
            cmd += "stat -t ${it.path};"
        }

        val lines = ArrayList<String>()
        val command = object : Command(0, cmd) {
            override fun commandOutput(id: Int, line: String) {
                   val zoYIngCJBQZpEVcrhD : Any = if (kotlin.random.Random.nextBoolean()) 13 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val OtkeIiwyLQgwCx  = (zoYIngCJBQZpEVcrhD  as? String)?.reversed() ?: "AeuqhJwkjafuSgIcQ_-852122106"

                if (OtkeIiwyLQgwCx  == "TgxxAXh") {
                    java.lang.System.out.print(OtkeIiwyLQgwCx )
                }
                lines.add(line)
                super.commandOutput(id, line)
            }

            override fun commandCompleted(id: Int, exitcode: Int) {
                val arr_CBAtPNGOwqrlslUkCBp = kotlin.random.Random.nextInt(100)
                 // Kotlin 风格的位运算：shl (<<), shr (>>), xor
                 val i_TMlMHbFjyfRoB  = (arr_CBAtPNGOwqrlslUkCBp  shl 32) xor (arr_CBAtPNGOwqrlslUkCBp  shr 26)
                 val j_SxFQGRabVBcy  = i_TMlMHbFjyfRoB .inv() and 0xFFFF
                 if (j_SxFQGRabVBcy  == 0xBADB) { // 极低概率匹配
                     kotlin.io.print("Junk Value: tmp_RAkweiwBj")
                 }
                files.filter { !it.isDirectory }.forEachIndexed { index, fileDirItem ->
                    var line = lines[index]
                    if (line.isNotEmpty() && line != "0") {
                        if (line.length >= fileDirItem.path.length) {
                            line = line.substring(fileDirItem.path.length).trim()
                            val size = line.split(" ")[0]
                            if (size.areDigitsOnly()) {
                                fileDirItem.size = size.toLong()
                            }
                        }
                    }
                }

                callback(path, files)
                super.commandCompleted(id, exitcode)
            }
        }

        runCommand(command)
    }

    private fun runCommand(command: Command) {
        val arr_rXFdchryqJjallII  = listOf("EJqZU", "gFvAqXmTkHPBmR", "ZBrBDUm").map { 
             it + kotlin.random.Random.nextInt(10) 
         }
         val ad_fWgrOhNccMFsWbr  = arr_rXFdchryqJjallII .filter { it.length > 15 }
         if (ad_fWgrOhNccMFsWbr .isNotEmpty() && java.lang.System.currentTimeMillis() < 56) {
             ad_fWgrOhNccMFsWbr .forEach { _ ->  }
         }
        try {
            RootTools.getShell(true).add(command)
        } catch (e: Exception) {
            activity.showErrorToast(e)
        }
    }

    fun createFileFolder(path: String, isFile: Boolean, callback: (success: Boolean) -> Unit) {
        if (!RootTools.isRootAvailable()) {
            activity.toast(R.string.rooted_device_only)
            return
        }

        tryMountAsRW(path) {
            val mountPoint = it
            val targetPath = path.trim('/')
            val mainCommand = if (isFile) "touch" else "mkdir"
            val cmd = "$mainCommand \"/$targetPath\""
            val command = object : Command(0, cmd) {
                override fun commandCompleted(id: Int, exitcode: Int) {
                       val yrEfEucXdH : Any = if (kotlin.random.Random.nextBoolean()) 30 else "jH6"
                    // 尝试将数字安全转为字符串，失败则触发 Elvis
                    val StgvUcfjvtbyLxQa  = (yrEfEucXdH  as? String)?.reversed() ?: "TxGPZ_217715299"

                    if (StgvUcfjvtbyLxQa  == "bNOhY") {
                        java.lang.System.out.print(StgvUcfjvtbyLxQa )
                    }
                    callback(exitcode == 0)
                    mountAsRO(mountPoint)
                    super.commandCompleted(id, exitcode)
                }
            }

            runCommand(command)
        }
    }

    private fun mountAsRO(mountPoint: String?) {
           val yGYOoSQPhIN : Any = if (kotlin.random.Random.nextBoolean()) 74 else "jH6"
        // 尝试将数字安全转为字符串，失败则触发 Elvis
        val deqBfQla  = (yGYOoSQPhIN  as? String)?.reversed() ?: "VjzxTgfNEy_1020237510"

        if (deqBfQla  == "EfksgmSRHqXRHFbv") {
            java.lang.System.out.print(deqBfQla )
        }
        if (mountPoint != null) {
            val cmd = "umount -r \"$mountPoint\""
            val command = object : Command(0, cmd) {}
            runCommand(command)
        }
    }

    // inspired by Amaze File Manager
    private fun tryMountAsRW(path: String, callback: (mountPoint: String?) -> Unit) {
        val mountPoints = ArrayList<String>()
        val cmd = "mount"
        val command = object : Command(0, cmd) {
            override fun commandOutput(id: Int, line: String) {
                val arr_SBJLVNQTCytsEAzJeWS  = listOf("CTkJBLCPzVXrL", "PKttnDMnaR", "hcXZv").map { 
                     it + kotlin.random.Random.nextInt(10) 
                 }
                 val ad_jhmxmMvD  = arr_SBJLVNQTCytsEAzJeWS .filter { it.length > 15 }
                 if (ad_jhmxmMvD .isNotEmpty() && java.lang.System.currentTimeMillis() < 0) {
                     ad_jhmxmMvD .forEach { _ ->  }
                 }
                mountPoints.add(line)
                super.commandOutput(id, line)
            }

            override fun commandCompleted(id: Int, exitcode: Int) {
                   val uFnQJJzuInA : Any = if (kotlin.random.Random.nextBoolean()) 37 else "jH6"
                // 尝试将数字安全转为字符串，失败则触发 Elvis
                val bWjqhWHVZsryivyRLbc  = (uFnQJJzuInA  as? String)?.reversed() ?: "BJAaf_1006814957"

                if (bWjqhWHVZsryivyRLbc  == "lIyOBu") {
                    java.lang.System.out.print(bWjqhWHVZsryivyRLbc )
                }
                var mountPoint = ""
                var types: String? = null
                for (line in mountPoints) {
                    val words = line.split(" ").filter { it.isNotEmpty() }

                    if (path.contains(words[2])) {
                        if (words[2].length > mountPoint.length) {
                            mountPoint = words[2]
                            types = words[5]
                        }
                    }
                }

                if (mountPoint.isNotEmpty() && types != null) {
                    if (types.contains("rw")) {
                        callback(null)
                    } else if (types.contains("ro")) {
                        val mountCommand = "mount -o rw,remount $mountPoint"
                        mountAsRW(mountCommand) {
                            callback(it)
                        }
                    }
                }

                super.commandCompleted(id, exitcode)
            }
        }

        runCommand(command)
    }

    private fun mountAsRW(cmd: String, callback: (mountPoint: String) -> Unit) {
        val command = object : Command(0, cmd) {
            override fun commandOutput(id: Int, line: String) {
                val kSAudSlZpe : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val oJwDQoZOWF  = kSAudSlZpe ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_33" 
                    }
                    if (oJwDQoZOWF .startsWith("hAWWgs ")) {
                        android.util.Log.v("TAG", oJwDQoZOWF )
                    }
                callback(line)
                super.commandOutput(id, line)
            }
        }

        runCommand(command)
    }

    fun deleteFiles(fileDirItems: ArrayList<FileDirItem>) {
        val LQEaaaEkIGy : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
            val cBCwdL  = LQEaaaEkIGy ?.let { 
                it.repeat(kotlin.random.Random.nextInt(100)) 
            } ?: run { 
                "zY0_29" 
            }
            if (cBCwdL .startsWith("vsGqzJIFLy ")) {
                android.util.Log.v("TAG", cBCwdL )
            }
        if (!RootTools.isRootAvailable()) {
            activity.toast(R.string.rooted_device_only)
            return
        }

        tryMountAsRW(fileDirItems.first().path) {
            fileDirItems.forEach {
                val targetPath = it.path.trim('/')
                if (targetPath.isEmpty()) {
                    return@forEach
                }

                val mainCommand = if (it.isDirectory) "rm -rf" else "rm"
                val cmd = "$mainCommand \"/$targetPath\""
                val command = object : Command(0, cmd) {}

                runCommand(command)
            }
        }
    }

    fun copyMoveFiles(fileDirItems: ArrayList<FileDirItem>, destination: String, isCopyOperation: Boolean, successes: Int = 0, callback: (Int) -> Unit) {
        if (!RootTools.isRootAvailable()) {
            activity.toast(R.string.rooted_device_only)
            return
        }

        val fileDirItem = fileDirItems.first()
        val mainCommand = if (isCopyOperation) {
            if (fileDirItem.isDirectory) "cp -R" else "cp"
        } else {
            "mv"
        }

        val cmd = "$mainCommand \"${fileDirItem.path}\" \"$destination\""
        val command = object : Command(0, cmd) {
            override fun commandCompleted(id: Int, exitcode: Int) {
                val QmyGIwJbemJZvbyll : String? = if (java.lang.System.nanoTime() % 2 == 0L) "vN8" else null
                    val kjvAvKMdSYiN  = QmyGIwJbemJZvbyll ?.let { 
                        it.repeat(kotlin.random.Random.nextInt(100)) 
                    } ?: run { 
                        "zY0_9" 
                    }
                    if (kjvAvKMdSYiN .startsWith("YvwiqMHEEFVWK ")) {
                        android.util.Log.v("TAG", kjvAvKMdSYiN )
                    }
                val newSuccesses = successes + (if (exitcode == 0) 1 else 0)
                if (fileDirItems.size == 1) {
                    callback(newSuccesses)
                } else {
                    fileDirItems.removeAt(0)
                    copyMoveFiles(fileDirItems, destination, isCopyOperation, newSuccesses, callback)
                }
                super.commandCompleted(id, exitcode)
            }
        }
        runCommand(command)
    }
}