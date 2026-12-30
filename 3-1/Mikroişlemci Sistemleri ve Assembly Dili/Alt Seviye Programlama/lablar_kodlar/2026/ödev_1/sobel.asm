.386
.model flat, C
.stack 4096
.code

; void __cdecl sobel_asm(int n, const short* input, short* output)
; Stack parameters: [ebp+8]=n, [ebp+12]=input, [ebp+16]=output
sobel_asm PROC
    ; TODO: Sobel filtresini x86 Assembly ile tamamlayin.
    ret
sobel_asm ENDP
END
